package com.BlackSouls.BlackSoulsMod.fabric.event;

public class Event {
    public enum Result {
        DEFAULT,
        ALLOW,
        DENY
    }

    private boolean canceled;
    private Result result = Result.DEFAULT;

    public boolean isCanceled() {
        return canceled;
    }

    public void setCanceled(boolean canceled) {
        this.canceled = canceled;
    }

    public boolean isCancelable() {
        return true;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }
}
