package com.cgvsu.objwriter;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;

public class ObjWriter {

	private static final String OBJ_VERTEX_TOKEN = "v";
	private static final String OBJ_TEXTURE_TOKEN = "vt";
	private static final String OBJ_NORMAL_TOKEN = "vn";
	private static final String OBJ_FACE_TOKEN = "f";

	public static String write(Model model) {
		if (model == null) {
			throw new IllegalArgumentException("Model is null.");
		}

		StringBuilder result = new StringBuilder();

		for (Vector3f vertex : model.vertices) {
			result.append(OBJ_VERTEX_TOKEN).append(" ").append(formatVertex(vertex)).append("\n");
		}

		for (Vector2f textureVertex : model.textureVertices) {
			result.append(OBJ_TEXTURE_TOKEN).append(" ").append(formatTextureVertex(textureVertex)).append("\n");
		}

		for (Vector3f normal : model.normals) {
			result.append(OBJ_NORMAL_TOKEN).append(" ").append(formatNormal(normal)).append("\n");
		}

		for (Polygon polygon : model.polygons) {
			result.append(OBJ_FACE_TOKEN).append(" ").append(formatFace(polygon)).append("\n");
		}

		return result.toString();
	}

	protected static String formatVertex(Vector3f vertex) {
		return vertex.x + " " + vertex.y + " " + vertex.z;
	}

	protected static String formatTextureVertex(Vector2f textureVertex) {
		return textureVertex.x + " " + textureVertex.y;
	}

	protected static String formatNormal(Vector3f normal) {
		return normal.x + " " + normal.y + " " + normal.z;
	}

	protected static String formatFace(Polygon polygon) {
		ArrayList<Integer> vertexIndices = polygon.getVertexIndices();
		ArrayList<Integer> textureVertexIndices = polygon.getTextureVertexIndices();
		ArrayList<Integer> normalIndices = polygon.getNormalIndices();

		boolean hasTextureVertices = !textureVertexIndices.isEmpty();
		boolean hasNormals = !normalIndices.isEmpty();

		StringBuilder result = new StringBuilder();
		for (int i = 0; i < vertexIndices.size(); ++i) {
			if (i > 0) {
				result.append(" ");
			}

			Integer textureVertexIndex = hasTextureVertices ? textureVertexIndices.get(i) : null;
			Integer normalIndex = hasNormals ? normalIndices.get(i) : null;

			result.append(formatFaceWord(vertexIndices.get(i), textureVertexIndex, normalIndex));
		}
		return result.toString();
	}

	protected static String formatFaceWord(int vertexIndex, Integer textureVertexIndex, Integer normalIndex) {
		String result = Integer.toString(vertexIndex + 1);

		if (textureVertexIndex != null && normalIndex != null) {
			result += "/" + (textureVertexIndex + 1) + "/" + (normalIndex + 1);
		} else if (textureVertexIndex != null) {
			result += "/" + (textureVertexIndex + 1);
		} else if (normalIndex != null) {
			result += "//" + (normalIndex + 1);
		}

		return result;
	}
}
