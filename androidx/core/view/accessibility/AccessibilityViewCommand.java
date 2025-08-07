package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;

public interface AccessibilityViewCommand {
    public static abstract class CommandArguments {
        Bundle mBundle;

        public void Wwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }
    }

    public static final class MoveAtGranularityArguments extends CommandArguments {
        public int ih() {
        }

        public boolean ii() {
            return this.mBundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        }
    }

    public static final class MoveHtmlArguments extends CommandArguments {
        public String ij() {
        }
    }

    public static final class MoveWindowArguments extends CommandArguments {
        public int getX() {
        }

        public int getY() {
        }
    }

    public static final class ScrollToPositionArguments extends CommandArguments {
        public int getColumn() {
        }

        public int getRow() {
        }
    }

    public static final class SetProgressArguments extends CommandArguments {
        public float getProgress() {
        }
    }

    public static final class SetSelectionArguments extends CommandArguments {
        public int getEnd() {
        }

        public int getStart() {
        }
    }

    public static final class SetTextArguments extends CommandArguments {
        public CharSequence getText() {
        }
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, CommandArguments arg2);
}

