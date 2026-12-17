package com.cgvsu.objwriter;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.objreader.ObjReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

class ObjWriterTest {

    @Test
    public void testFormatVertex01() {
        final Vector3f vertex = new Vector3f(1.01f, 1.02f, 1.03f);
        final String result = ObjWriter.formatVertex(vertex);
        Assertions.assertEquals("1.01 1.02 1.03", result);
    }

    @Test
    public void testFormatVertex02() {
        final Vector3f vertex = new Vector3f(0f, -0.5f, 100f);
        final String result = ObjWriter.formatVertex(vertex);
        Assertions.assertEquals("0.0 -0.5 100.0", result);
    }

    @Test
    public void testFormatTextureVertex01() {
        final Vector2f textureVertex = new Vector2f(0.3f, 0.7f);
        final String result = ObjWriter.formatTextureVertex(textureVertex);
        Assertions.assertEquals("0.3 0.7", result);
    }

    @Test
    public void testFormatNormal01() {
        final Vector3f normal = new Vector3f(0.66f, 0.66f, -0.33f);
        final String result = ObjWriter.formatNormal(normal);
        Assertions.assertEquals("0.66 0.66 -0.33", result);
    }

    @Test
    public void testFormatFaceWord01() {
        final String result = ObjWriter.formatFaceWord(0, null, null);
        Assertions.assertEquals("1", result);
    }

    @Test
    public void testFormatFaceWord02() {
        final String result = ObjWriter.formatFaceWord(0, 1, null);
        Assertions.assertEquals("1/2", result);
    }

    @Test
    public void testFormatFaceWord03() {
        final String result = ObjWriter.formatFaceWord(0, 1, 2);
        Assertions.assertEquals("1/2/3", result);
    }

    @Test
    public void testFormatFaceWord04() {
        final String result = ObjWriter.formatFaceWord(0, null, 2);
        Assertions.assertEquals("1//3", result);
    }

    @Test
    public void testFormatFace01() {
        final Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        final String result = ObjWriter.formatFace(polygon);
        Assertions.assertEquals("1 2 3", result);
    }

    @Test
    public void testFormatFace02() {
        final Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(1, 2, 3, 4)));
        final String result = ObjWriter.formatFace(polygon);
        Assertions.assertEquals("1/2 2/3 3/4 4/5", result);
    }

    @Test
    public void testFormatFace03() {
        final Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(2, 3, 4)));
        final String result = ObjWriter.formatFace(polygon);
        Assertions.assertEquals("1//3 2//4 3//5", result);
    }

    @Test
    public void testFormatFace04() {
        final Polygon polygon = new Polygon();
        polygon.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        polygon.setNormalIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        final String result = ObjWriter.formatFace(polygon);
        Assertions.assertEquals("1/1/1 2/2/2 3/3/3", result);
    }

    @Test
    public void testWriteEmptyModel() {
        final Model model = new Model();
        Assertions.assertEquals("", ObjWriter.write(model));
    }

    @Test
    public void testWriteNullModel() {
        try {
            ObjWriter.write(null);
            Assertions.fail();

        } catch (IllegalArgumentException exception) {
            Assertions.assertEquals("Model is null.", exception.getMessage());
        }
    }

    @Test
    public void testWriteModel01() {
        final String fileContent = "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n";
        final Model model = ObjReader.read(fileContent);

        final String result = ObjWriter.write(model);
        final String expectedResult = "v 0.0 0.0 0.0\n"
                + "v 1.0 0.0 0.0\n"
                + "v 0.0 1.0 0.0\n"
                + "f 1 2 3\n";
        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    public void testWriteModel02() {
        final String fileContent = "v 0 0 0\nv 1 0 0\nv 0 1 0\n"
                + "vt 0 0\nvt 1 0\nvt 0 1\n"
                + "vn 0 0 1\n"
                + "f 1/1/1 2/2/1 3/3/1\n";
        final Model model = ObjReader.read(fileContent);

        final String result = ObjWriter.write(model);
        final String expectedResult = "v 0.0 0.0 0.0\n"
                + "v 1.0 0.0 0.0\n"
                + "v 0.0 1.0 0.0\n"
                + "vt 0.0 0.0\n"
                + "vt 1.0 0.0\n"
                + "vt 0.0 1.0\n"
                + "vn 0.0 0.0 1.0\n"
                + "f 1/1/1 2/2/1 3/3/1\n";
        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    public void testWriteModel03() {
        final String fileContent = "v 0 0 0\nv 1 0 0\nv 0 1 0\n"
                + "vn 0 0 1\nvn 0 0 1\nvn 0 0 1\n"
                + "f 1//1 2//2 3//3\n";
        final Model model = ObjReader.read(fileContent);

        final String result = ObjWriter.write(model);
        final String expectedResult = "v 0.0 0.0 0.0\n"
                + "v 1.0 0.0 0.0\n"
                + "v 0.0 1.0 0.0\n"
                + "vn 0.0 0.0 1.0\n"
                + "vn 0.0 0.0 1.0\n"
                + "vn 0.0 0.0 1.0\n"
                + "f 1//1 2//2 3//3\n";
        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    public void testRoundTrip01() {
        final String fileContent = "v 0 0 0\nv 1 0 0\nv 0 1 0\n"
                + "vt 0 0\nvt 1 0\nvt 0 1\n"
                + "vn 0 0 1\n"
                + "f 1/1/1 2/2/1 3/3/1\n";

        final Model model = ObjReader.read(fileContent);
        final Model resultModel = ObjReader.read(ObjWriter.write(model));
        assertModelsEqual(model, resultModel);
    }

    @Test
    public void testRoundTrip02() {
        final String fileContent = "v 0 0 0\nv 1 0 0\nv 1 1 0\nv 0 1 0\nf 1 2 3 4\n";

        final Model model = ObjReader.read(fileContent);
        final String writtenContent = ObjWriter.write(model);
        final Model resultModel = ObjReader.read(writtenContent);

        Assertions.assertEquals("v 0.0 0.0 0.0\n"
                + "v 1.0 0.0 0.0\n"
                + "v 1.0 1.0 0.0\n"
                + "v 0.0 1.0 0.0\n"
                + "f 1 2 3 4\n", writtenContent);
        Assertions.assertTrue(resultModel.textureVertices.isEmpty());
        Assertions.assertTrue(resultModel.normals.isEmpty());
        assertModelsEqual(model, resultModel);
    }

    private void assertModelsEqual(Model expected, Model result) {
        Assertions.assertEquals(expected.vertices.size(), result.vertices.size());
        for (int i = 0; i < expected.vertices.size(); ++i) {
            Assertions.assertTrue(expected.vertices.get(i).equals(result.vertices.get(i)));
        }

        Assertions.assertEquals(expected.textureVertices.size(), result.textureVertices.size());
        for (int i = 0; i < expected.textureVertices.size(); ++i) {
            final Vector2f expectedTextureVertex = expected.textureVertices.get(i);
            final Vector2f resultTextureVertex = result.textureVertices.get(i);
            Assertions.assertEquals(expectedTextureVertex.x, resultTextureVertex.x, 1e-7f);
            Assertions.assertEquals(expectedTextureVertex.y, resultTextureVertex.y, 1e-7f);
        }

        Assertions.assertEquals(expected.normals.size(), result.normals.size());
        for (int i = 0; i < expected.normals.size(); ++i) {
            Assertions.assertTrue(expected.normals.get(i).equals(result.normals.get(i)));
        }

        Assertions.assertEquals(expected.polygons.size(), result.polygons.size());
        for (int i = 0; i < expected.polygons.size(); ++i) {
            final Polygon expectedPolygon = expected.polygons.get(i);
            final Polygon resultPolygon = result.polygons.get(i);
            Assertions.assertEquals(expectedPolygon.getVertexIndices(), resultPolygon.getVertexIndices());
            Assertions.assertEquals(expectedPolygon.getTextureVertexIndices(), resultPolygon.getTextureVertexIndices());
            Assertions.assertEquals(expectedPolygon.getNormalIndices(), resultPolygon.getNormalIndices());
        }
    }
}
