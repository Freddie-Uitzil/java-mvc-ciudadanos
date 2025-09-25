package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ValidationResult {
    public final boolean ok;
    public final List<String> messages;
    private ValidationResult(boolean ok, List<String> messages) {
        this.ok = ok;
        this.messages = messages;
    }
    public static ValidationResult ok(){ return new ValidationResult(true, Collections.singletonList("OK")); }
    public static ValidationResult fail(String... msgs){ return new ValidationResult(false, Arrays.asList(msgs)); }
    public static ValidationResult from(List<String> errors){
        return errors.isEmpty()? ok() : new ValidationResult(false, new ArrayList<>(errors));
    }
}