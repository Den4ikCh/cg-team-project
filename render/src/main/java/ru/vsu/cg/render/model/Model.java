package ru.vsu.cg.render.model;

import ru.vsu.cg.math.Vector2f;
import ru.vsu.cg.math.Vector3f;

//import java.awt.*;
import java.util.ArrayList;

public class Model {

    public ArrayList<Vector3f> vertices = new ArrayList<Vector3f>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<Vector2f>();
    public ArrayList<Vector3f> normals = new ArrayList<Vector3f>();
    public ArrayList<Polygon> polygons = new ArrayList<Polygon>();
}
