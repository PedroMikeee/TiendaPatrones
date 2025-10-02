import javax.swing.SwingUtilities;
import model.StoreModel;
import view.MainView;
import controller.StoreController;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StoreModel model = new StoreModel();
            MainView view = new MainView();
            new StoreController(model, view).start();
        });
    }
}