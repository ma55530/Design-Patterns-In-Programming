import graphics.GraphicalObject;
import graphics.shapes.LineSegment;
import graphics.shapes.Oval;
import model.DocumentModel;
import ui.Canvas;
import ui.GUI;

import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.List;


//Design patterns:
//Observer - GraphicalObject<->GraphicalObjectListener i DocumentModel<->DocumentModelListener
//           Canvas listens to the model!!
//Composite - CompositeShape
//Prototype - GraphicalObject.duplicate(); ToolBar containts the  prototypes, AddShapeState clones
//Iterator - things like model.list() i CompositeShape.children (for-each)
//State - States +
//Proxy - Collections.unmodifiableList -> roObjects, roSelectedObjects (DocumentModel)
//Factory - ToolBar.loadNative: shapeID ("@LINE"/"@OVAL"/"@COMP")  prototip -> proto.load(...)
//Bridge - render(Renderer) -  G2DRendererImpl/SVGRendererImpl
//Visitor - render(Renderer) => accept(Visitor)

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DocumentModel model = new DocumentModel();

            List<GraphicalObject> prototypes = new ArrayList<>(); //new graphical objects we want to make!!
            prototypes.add(new LineSegment());
            prototypes.add(new Oval());
//            prototypes.add(null); if I uncomment this line, the program crashes!!

            GUI gui = new GUI();
            Canvas canvas = new Canvas(model, gui);
            gui.setCanvas(canvas);

            InitializePainter.initialize(gui, model, canvas, prototypes);
        });
    }
}
