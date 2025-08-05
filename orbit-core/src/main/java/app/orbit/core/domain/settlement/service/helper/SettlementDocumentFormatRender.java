package app.orbit.core.domain.settlement.service.helper;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Component;
import java.io.*;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class SettlementDocumentFormatRender {

    public ByteArrayOutputStream create(String template) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            // OutputStream outputStream = new FileOutputStream(outputFolder); // 로컬 경로에 파일을 저장할 경우에 사용한다.
            PdfRendererBuilder builder = new PdfRendererBuilder();

            // 성능 향상 옵션을 적용한다.
            builder.useFastMode();
            // 한글 폰트를 적용한다.
            // this.load(builder, List.of(Pair.of("static/PretendardVariable.ttf", "Pretendard")));
            this.load(builder, List.of(
                    Pair.of("/fonts/PretendardVariable.ttf", "Pretendard")
            ));
            // HTML 템플릿을 적용한다. [2번째 매개변수는 이미지 상대 경로를 지정할 때 사용한다.]
            builder.withHtmlContent(template, null);
            builder.toStream(outputStream);
            builder.run();

            return outputStream;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void load(PdfRendererBuilder builder, List<Pair<String, String>> fontPaths) throws IOException {
        for (Pair<String, String> fontPath : fontPaths) {
            ClassPathResource resource = new ClassPathResource(fontPath.getFirst());
            File tempFile = File.createTempFile("font", ".ttf");

            try (InputStream in = resource.getInputStream(); OutputStream out = new FileOutputStream(tempFile)) {
                in.transferTo(out);
            }

            // 폰트를 적용한다. [1번째 매개변수: 폰트 파일 경로, 2번째 매개변수: HTML 템플릿에서 사용할 폰트 이름 (null = 폰트 내부의 이름 사용)]
            builder.useFont(tempFile, fontPath.getSecond());
        }
    }
}