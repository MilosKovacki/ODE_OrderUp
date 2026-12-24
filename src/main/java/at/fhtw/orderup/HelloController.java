package at.fhtw.orderup;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private void onOpenWaiter(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloController.class.getResource("/at/fhtw/orderup/waiter-view.fxml")
        );
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("OrderUp – Kellner");
        stage.setScene(new Scene(root, 820, 500));
        stage.show();
    }
}