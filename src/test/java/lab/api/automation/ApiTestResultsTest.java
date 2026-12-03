
package lab.api.automation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
public class ApiTestResultsTest {

    @Test
    void shouldReturnSixStatusCodes() {

        int[] expected = {200, 201, 400, 401, 404, 500};

        int[] actual = ApiTestResults.getStatusCodes();

        assertArrayEquals(expected, actual);
    }

    @Test

    void shouldCountErrorStatusCodes(){

        int[] statusCodes = {200, 201, 400, 401, 404, 500};


        int actual = ApiTestResults.countErrors(statusCodes);

        assertEquals(4, actual);
    }


    @Test
    void shouldReturnFirstErrorStatusCode() {

    int[] statusCodes = {200, 201, 404, 500, 401};

    int actual = ApiTestResults.findFirstError(statusCodes);

    assertEquals(404, actual);
    }

    @Test
    void shouldReturnMinusOneWhenNoErrorsExist() {

    int[] statusCodes = {200, 201, 204};

    int actual = ApiTestResults.findFirstError(statusCodes);

    assertEquals(-1, actual);
    }


    @Test
    void shouldReturnAllErrorStatusCodes() {

    int[] statusCodes = {200, 404, 201, 500, 401};

    List<Integer> expected = List.of(404, 500, 401);

    List<Integer> actual =
            ApiTestResults.findAllErrors(statusCodes);

    assertEquals(expected, actual);
}

    @Test
    void shouldReturnEmptyListWhenNoErrorsExist() {

    int[] statusCodes = {200, 201, 204};

    List<Integer> expected = List.of();

    List<Integer> actual =
            ApiTestResults.findAllErrors(statusCodes);

    assertEquals(expected, actual);
}

    @Test
    void shouldReturnHighestErrorStatusCode() {

    int[] statusCodes = {200, 404, 201, 503, 500};

    int actual = ApiTestResults.findHighestError(statusCodes);

    assertEquals(503, actual);
}

    @Test
    void shouldReturnMinusOneWhenNoErrorsExistForHighestError() {

    int[] statusCodes = {200, 201, 204};

    int actual = ApiTestResults.findHighestError(statusCodes);

    assertEquals(-1, actual);


}

     @Test
    void shouldReturnMinusOneForEmptyArray() {
    int[] codes = {};

    int actual = ApiTestResults.findHighestError(codes);

    assertEquals(-1, actual);
}

    @Test
    void shouldCountOnlyServerErrors(){

        int[] codes = {200, 400, 500, 503, 404, 599, 600};

        int actual = ApiTestResults.countServerErrors(codes);

        assertEquals(3, actual);
    }

    @Test
    void shouldReturnZeroWhenNoServerErrorsExist() {
    int[] codes = {200, 400, 404, 499, 600};

    int actual = ApiTestResults.countServerErrors(codes);

    assertEquals(0, actual);

}
}
