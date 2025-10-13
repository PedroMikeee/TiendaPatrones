import javax.swing.SwingUtilities;
import controller.*;
import repository.*;
import service.*;
import view.swing.MainWindow;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Wiring MVC
            var catalogRepo = new CatalogRepository();
            var cartRepo = new CartRepository();
            var catalogSrv = new CatalogService(catalogRepo);
            var cartSrv = new CartService(catalogRepo, cartRepo);

            var catalogCtl = new CatalogController(catalogSrv);
            var cartCtl = new CartController(cartSrv);

            catalogCtl.seed(); // carga catálogo demo

            new MainWindow(catalogCtl, cartCtl).setVisible(true);
        });
    }
}
