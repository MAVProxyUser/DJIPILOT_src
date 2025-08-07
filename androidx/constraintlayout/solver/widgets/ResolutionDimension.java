package androidx.constraintlayout.solver.widgets;

public class ResolutionDimension extends ResolutionNode {
    float value;

    public void Sssssss(int v) {
        if(this.state == 0 || this.value != ((float)v)) {
            this.value = (float)v;
            if(this.state == 1) {
                this.invalidate();
            }
            this.dX();
        }
    }

    public void remove() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ResolutionNode
    public void reset() {
    }
}

