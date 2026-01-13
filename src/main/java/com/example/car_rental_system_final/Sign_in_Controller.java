package com.example.car_rental_system_final;

import com.example.car_rental_system_final.auth.GoogleOAuthDesktop;
import com.example.car_rental_system_final.auth.JwtTokenProvider;
import com.example.car_rental_system_final.auth.SocialAuthProvider;
import com.example.car_rental_system_final.models.User;
import com.example.car_rental_system_final.models.UserInfo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.Node;

import java.io.IOException;

public class Sign_in_Controller {
    @FXML
    private ImageView Logo;

    @FXML
    private ImageView Car;
    @FXML
    private Button signIn;
    @FXML
    private Button googleSignIn;

    private Stage primaryStage;
    private String refreshToken;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private Hyperlink SignUp;
    @FXML
    private TextField LoginField;
    @FXML
    private PasswordField PasswordField;
    @FXML
    private Label errorLabel;

    @FXML
    public void initialize(){
        Image image = new Image(getClass().getResource("/images/car.png").toExternalForm());
        Car.setImage(image);

        Image image1 = new Image(getClass().getResource("/images/logo.png").toExternalForm());
        Logo.setImage(image1);
    }

    @FXML
    private void onClickButtonSignIn(){
        User user = new User();
        user.setUser_email(LoginField.getText());
        user.setUser_phone(LoginField.getText());
        user.setUser_password(PasswordField.getText());
        
        boolean userExists = UserDB.isUserExist(user);
        boolean adminExists = UserDB.isAdminExist(user);

        if (userExists || adminExists) {
            user = userExists ? UserDB.getUserInfo(user) : UserDB.getAdminInfo(user);

            String accessToken = JwtTokenProvider.generateAccessToken(user.getUser_email(), String.valueOf(user.getUser_id()));
            refreshToken = JwtTokenProvider.generateRefreshToken(user.getUser_email(), String.valueOf(user.getUser_id()));

            UserDB.storeRefreshToken(String.valueOf(user.getUser_id()), refreshToken);

            Car_Rental_System.updateUserInfo(user.getUser_name(), user.getUser_id());

            if (adminExists) {
                navigateToAdminPage();
            } else {
                navigateToMainPage();
            }
        } else {
            errorLabel.setText("Неверный email или пароль");
        }
    }

    @FXML
    private void onClickGoogleSignIn(ActionEvent event) {
        try {
            UserInfo userInfo = SocialAuthProvider.verifyGoogleToken(null);

            if (userInfo != null) {
                System.out.println("Успешный вход через Google: " + userInfo.getEmail());

                String accessToken = JwtTokenProvider.generateAccessToken(userInfo.getEmail(), userInfo.getId());
                refreshToken = JwtTokenProvider.generateRefreshToken(userInfo.getEmail(), userInfo.getId());

                UserDB.storeRefreshToken(userInfo.getId(), refreshToken);

                Car_Rental_System.updateUserInfo(userInfo.getName(), Integer.parseInt(userInfo.getId()));

                navigateToMainPage();
            } else {
                errorLabel.setText("Ошибка аутентификации через Google");
                System.out.println("Ошибка аутентификации через Google");
            }
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("Ошибка при входе через Google: " + e.getMessage());
            System.out.println("Ошибка при входе через Google: " + e.getMessage());
        }
    }

    @FXML
    private void onClickLinkSignUp() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Sign_up.fxml"));
            Parent signUpPage = fxmlLoader.load();

            Sign_up_Controller signUpController = fxmlLoader.getController();
            signUpController.setPrimaryStage(primaryStage);

            primaryStage.getScene().setRoot(signUpPage);
            primaryStage.setTitle("Sign in page");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void navigateToMainPage(){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Main_Page.fxml"));
            Parent mainPage = fxmlLoader.load();

            MainPageController mainPageController = fxmlLoader.getController();
            mainPageController.setPrimaryStage(primaryStage);

            primaryStage.getScene().setRoot(mainPage);
            primaryStage.setTitle("Main page");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void navigateToAdminPage(){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Admin_Page.fxml"));
            Parent mainPage = fxmlLoader.load();

            AdminPageController adminPageController = fxmlLoader.getController();
            adminPageController.setPrimaryStage(primaryStage);

            primaryStage.getScene().setRoot(mainPage);
            primaryStage.setTitle("Admin page");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
