package courses.stud;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

public class HttpGradeValidationService implements GradeValidationService {
    @Override
    public boolean isValid(int grade) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet("http://localhost:5352/checkGrade?grade=" + grade);
            try (CloseableHttpResponse response = client.execute(request)) {
                String body = EntityUtils.toString(response.getEntity());
                return Boolean.parseBoolean(body);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to validate grade", e);
        }
    }
}

