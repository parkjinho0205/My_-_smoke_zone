package command.zone;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CsvReader {

	// CSV 파일 → [ {제목: 값, ...}, ... ]
	public static List<Map<String, String>> read(InputStream in) throws Exception {
		String text = decode(readBytes(in));
		List<List<String>> lines = parse(text);
		List<Map<String, String>> rows = new ArrayList<Map<String, String>>();
		if (lines.size() < 2) return rows;

		List<String> head = lines.get(0);
		for (int i = 1; i < lines.size(); i++) {
			List<String> cols = lines.get(i);
			Map<String, String> m = new HashMap<String, String>();
			for (int c = 0; c < head.size() && c < cols.size(); c++) {
				m.put(head.get(c).trim(), cols.get(c));
			}
			rows.add(m);
		}
		return rows;
	}

	private static byte[] readBytes(InputStream in) throws Exception {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		byte[] buf = new byte[8192];
		int n;
		while ((n = in.read(buf)) != -1) out.write(buf, 0, n);
		return out.toByteArray();
	}

	// UTF-8 이 맞으면 UTF-8, 아니면 MS949 (EUC-KR)
	private static String decode(byte[] b) throws Exception {
		if (b.length >= 3 && (b[0] & 0xFF) == 0xEF && (b[1] & 0xFF) == 0xBB && (b[2] & 0xFF) == 0xBF) {
			return new String(b, 3, b.length - 3, StandardCharsets.UTF_8);   // BOM 있는 UTF-8
		}
		try {
			return StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(b)).toString();
		} catch (Exception e) {
			return new String(b, "MS949");
		}
	}

	// 따옴표 안의 쉼표, 줄바꿈까지 처리하는 CSV 나누기
	private static List<List<String>> parse(String text) {
		List<List<String>> lines = new ArrayList<List<String>>();
		List<String> cur = new ArrayList<String>();
		StringBuilder cell = new StringBuilder();
		boolean quoted = false;

		for (int i = 0; i < text.length(); i++) {
			char ch = text.charAt(i);
			if (quoted) {
				if (ch == '"') {
					if (i + 1 < text.length() && text.charAt(i + 1) == '"') { cell.append('"'); i++; }
					else quoted = false;
				} else cell.append(ch);
			} else if (ch == '"') {
				quoted = true;
			} else if (ch == ',') {
				cur.add(cell.toString().trim()); cell.setLength(0);
			} else if (ch == '\n' || ch == '\r') {
				if (ch == '\r' && i + 1 < text.length() && text.charAt(i + 1) == '\n') i++;
				cur.add(cell.toString().trim()); cell.setLength(0);
				if (!(cur.size() == 1 && cur.get(0).equals(""))) lines.add(cur);   // 빈 줄은 건너뜀
				cur = new ArrayList<String>();
			} else cell.append(ch);
		}
		if (cell.length() > 0 || !cur.isEmpty()) {
			cur.add(cell.toString().trim());
			lines.add(cur);
		}
		return lines;
	}
}