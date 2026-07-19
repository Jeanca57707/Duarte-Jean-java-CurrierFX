import javafx.application.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.fxml.FXMLLoader;

public class Main extends Application {


    @Override
    public void start(Stage primarStage)throws Exception{


        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/registro_paquete.fxml"));

        Scene scene = new Scene(loader.load());

        primarStage.setTitle("Currier Básico");
        primarStage.setScene(scene);
        primarStage.show();
    }
    public static void main(String[] args) throws Exception {

        launch(args);
    }
}
