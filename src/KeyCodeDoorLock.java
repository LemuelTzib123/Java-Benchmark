public class KeyCodeDoorLock {
    private String code;
    private Boolean locked;
    private Boolean hardLocked;
    private int failedAttempts;

    public KeyCodeDoorLock() {
        this.code = "0000";
        this.locked = true;
        this.hardLocked = false;
        this.failedAttempts = 0;
    }
    public Boolean enter_code(String enteredCode){
        if (hardLocked) {
            return false;
        }
        if (code.equals(enteredCode)) {
            locked = false;
            failedAttempts = 0;
            return true;
        }
        else{
            failedAttempts++;
            if (failedAttempts >= 3) {
                hardLocked = true;locked = true;
            }
            return false;
        }
    }
    public Boolean is_locked() {
        return locked;
    }
    public Boolean is_hard_locked(){
        return hardLocked;
    }
    public boolean reset(String newCode) {
        if(!locked) {
            code = newCode;
            return true;
        }
        return false;
    }
    public void lock() {
        locked = true;
    }

}