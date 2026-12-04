package lab4;

interface PipelineStage {

    void process();

    PipelineStage setNextStage(PipelineStage nextStage);

}

abstract class AbstractPipelineStage implements PipelineStage {

    private PipelineStage next;

    @Override
    public PipelineStage setNextStage(PipelineStage next) {
        this.next = next;
        return next;
    }

    protected void processNext() {
        if (next != null) {
            next.process();
        }
    }
}

class VertexShader extends AbstractPipelineStage {

    @Override
    public void process() {
        System.out.println("Vertex Shader");
        processNext();
    }
}

class PrimitiveAssembly extends AbstractPipelineStage {

    @Override
    public void process() {
        System.out.println("Primitive Assembly");
        processNext();
    }

}

class Rasterization extends AbstractPipelineStage {

    @Override
    public void process() {
        System.out.println("Rasterization");
        processNext();
    }

}

class FragmentShader extends AbstractPipelineStage {

    @Override
    public void process() {
        System.out.println("Fragment Shader");
        processNext();
    }
}

class ColorBlending extends AbstractPipelineStage {

    @Override
    public void process() {
        System.out.println("Color Blending");
        processNext();
    }
}

class GraphicsPipelineChain {

    private final PipelineStage firstStage;

    public GraphicsPipelineChain() {
        firstStage = new VertexShader();

        firstStage.setNextStage(new PrimitiveAssembly())
                .setNextStage(new Rasterization())
                .setNextStage(new FragmentShader())
                .setNextStage(new ColorBlending());
    }

    public void execute() {
        firstStage.process();
    }

}

class TestPipeline {

    public static void main(String[] args) {
        GraphicsPipelineChain pipeline = new GraphicsPipelineChain();

        pipeline.execute();
    }
}