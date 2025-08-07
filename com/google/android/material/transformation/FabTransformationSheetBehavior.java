package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.Map;

public class FabTransformationSheetBehavior extends FabTransformationBehavior {
    private Map importantForAccessibilityMap;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.google.android.material.transformation.FabTransformationBehavior
    protected FabTransformationSpec onCreateMotionSpec(Context context0, boolean z) {
    }

    @Override  // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected boolean onExpandedStateChange(View view0, View view1, boolean z, boolean z1) {
        this.updateImportantForAccessibility(view1, z);
        return super.onExpandedStateChange(view0, view1, z, z1);
    }

    private void updateImportantForAccessibility(View view0, boolean z) {
    }
}

