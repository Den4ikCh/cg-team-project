package ru.vsu.cg.render.operations;

import ru.vsu.cg.render.model.Model;
import ru.vsu.cg.render.model.Polygon;

//import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Triangulate {
    public static Model triangulate(Model m){
        Model result = new Model();
        for (Polygon p : m.polygons){
            result.polygons.addAll(triangulatePolygon(p));
        }
        result.vertices = new ArrayList<>(m.vertices);
        result.normals = new ArrayList<>(m.normals);
        result.textureVertices = new ArrayList<>(m.textureVertices);
        return result;
    }

    private static List<Polygon> triangulatePolygon(Polygon  p){
        List<Polygon> answer = new ArrayList<>();
        for (int i = 1; i < p.getVertexIndices().size() - 1; i++){
            int a = p.getVertexIndices().get(0);
            int b = p.getVertexIndices().get(i);
            int c = p.getVertexIndices().get(i + 1);
            Polygon rp = new Polygon();
            rp.getVertexIndices().add(a);
            rp.getVertexIndices().add(b);
            rp.getVertexIndices().add(c);
            answer.add(rp);
        }
        return answer;
    }



}
