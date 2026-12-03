
package lab.api.automation;

import java.util.ArrayList;
import java.util.List;

public class ApiTestResults {

    public static int[] getStatusCodes() {
        return new int[] {200, 201, 400, 401, 404, 500};
    }

    public static int countErrors(int[] statusCodes) {
        int errorCount = 0;
        for (int status : statusCodes) {
            if (status >= 400) {
                errorCount++;
            }
        }

        return errorCount;
    }

    public static int findFirstError(int[] statusCodes) {
        for (int status : statusCodes) {
            if (status>=400) {
                return status;
            }
        }
        return -1;
    }

    public static List<Integer> findAllErrors(int [] statusCodes) {

        List<Integer> errors = new ArrayList<>();
        for (int status : statusCodes) {
            if (status>=400) {
                errors.add(status);
            }
        }
        return errors;
    }

    public static int findHighestError(int[] statusCodes) {
        int highestError = -1;
        for (int status : statusCodes) {
            if (status >=400 && status > highestError){
                highestError = status;
            }


        }

        return highestError;
    }

    public static int countServerErrors(int[] statusCodes){

        int count = 0;
        for (int status : statusCodes) {
            if(status>=500 && status<=599){
                count++;
            }
        }
        return count;
    }

}