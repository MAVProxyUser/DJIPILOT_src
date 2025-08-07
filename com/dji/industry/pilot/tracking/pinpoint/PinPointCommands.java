package com.dji.industry.pilot.tracking.pinpoint;

import com.dji.mapkit.core.models.DJILatLng;
import io.reactivex.Completable;

public class PinPointCommands {
    public static class ClearPinPoint implements PinPointCommand {
        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class DeletePinPoint implements PinPointCommand {
        private int index;

        public DeletePinPoint(int v) {
            this.index = v;
        }

        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class RecordMapPinPoint implements PinPointCommand {
        private DJILatLng gpC;

        public RecordMapPinPoint(DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class RecordPinPoint implements PinPointCommand {
        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
            return "Record Pin Point";
        }
    }

    public static class StartRNGPoint implements PinPointCommand {
        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class StopRNGPoint implements PinPointCommand {
        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class UpdatePinPoint implements PinPointCommand {
        private DJILatLng gpC;
        private int index;

        public UpdatePinPoint(int v, DJILatLng dJILatLng0) {
        }

        @Override  // com.dji.industry.pilot.tracking.pinpoint.PinPointCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointService pinPointService0) {
        }

        @Override
        public String toString() {
        }
    }

}

