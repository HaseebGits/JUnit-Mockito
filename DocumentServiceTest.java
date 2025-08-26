import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.function.BooleanSupplier;

import static org.mockito.Mockito.*;

public class DocumentServiceTest {

    @Test
    void testPrintDocument() {
        Printer mockPrinter = Mockito.mock(Printer.class);
        DocumentService documentService = new DocumentService(mockPrinter);

        documentService.printDocument("Hello");
    verify(mockPrinter, times(1)).print("Hello");
    }
}
