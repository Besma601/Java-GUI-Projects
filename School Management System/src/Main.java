import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.*;
import javafx.geometry.*;

import javafx.beans.property.SimpleStringProperty;

public class Main extends Application {

    // Lists to store information
    ObservableList<Student> students = FXCollections.observableArrayList();
    ObservableList<Teacher> teachers = FXCollections.observableArrayList();
    ObservableList<Grade> grades = FXCollections.observableArrayList();

    Stage window;

    // ================= LOGIN =================

    public void start(Stage stage) {

        window = stage;

        Label title = new Label("School Management System");

        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button login = new Button("Login");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        layout.getChildren().addAll(
                title, username, password, login
        );

        login.setOnAction(e -> {

            if (username.getText().equals("admin") &&
                    password.getText().equals("1234")) {

                showMainPage();

            } else {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Incorrect username or password!");
                alert.show();

            }
        });

        Scene scene = new Scene(layout, 400, 300);

        window.setTitle("Login");
        window.setScene(scene);
        window.show();
    }

    // ================= MAIN PAGE =================

    public void showMainPage() {

        TabPane tabs = new TabPane();

        Tab studentTab = new Tab("Students");
        Tab teacherTab = new Tab("Teachers");
        Tab gradeTab = new Tab("Grades");

        studentTab.setContent(studentPage());
        teacherTab.setContent(teacherPage());
        gradeTab.setContent(gradePage());

        studentTab.setClosable(false);
        teacherTab.setClosable(false);
        gradeTab.setClosable(false);

        tabs.getTabs().addAll(
                studentTab, teacherTab, gradeTab
        );

        Scene scene = new Scene(tabs, 800, 550);

        window.setTitle("School Management System");
        window.setScene(scene);
    }

    // ================= STUDENT MANAGEMENT =================

    public VBox studentPage() {

        Label title = new Label("Student Management");

        TextField name = new TextField();
        name.setPromptText("Student Name");

        TextField age = new TextField();
        age.setPromptText("Age");

        TextField email = new TextField();
        email.setPromptText("Email");

        // Create TableView
        TableView<Student> table = new TableView<>();

        TableColumn<Student, String> nameColumn = new TableColumn<>("Name");

        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().name));

        TableColumn<Student, String> ageColumn = new TableColumn<>("Age");

        ageColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().age));

        TableColumn<Student, String> emailColumn = new TableColumn<>("Email");

        emailColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().email));

        table.getColumns().addAll(
                nameColumn, ageColumn, emailColumn
        );

        table.setItems(students);

        // Buttons
        Button add = new Button("Add");
        Button update = new Button("Update");
        Button delete = new Button("Delete");

        // ADD STUDENT
        add.setOnAction(e -> {

            if (!name.getText().isEmpty() &&
                    !age.getText().isEmpty() &&
                    !email.getText().isEmpty()) {

                students.add(new Student(
                        name.getText(),
                        age.getText(),
                        email.getText()
                ));

                name.clear();
                age.clear();
                email.clear();
            }
        });

        // UPDATE STUDENT
        update.setOnAction(e -> {

            Student selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {

                selected.name = name.getText();
                selected.age = age.getText();
                selected.email = email.getText();

                table.refresh();
            }
        });

        // DELETE STUDENT
        delete.setOnAction(e -> {

            Student selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {
                students.remove(selected);
            }
        });

        // When selecting a student, display their information
        table.setOnMouseClicked(e -> {

            Student selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {

                name.setText(selected.name);
                age.setText(selected.age);
                email.setText(selected.email);
            }
        });

        HBox buttons = new HBox(10, add, update, delete);

        VBox layout = new VBox(15,
                title, name, age, email, buttons, table);

        layout.setPadding(new Insets(20));

        return layout;
    }

    // ================= TEACHER MANAGEMENT =================

    public VBox teacherPage() {

        Label title = new Label("Teacher Management");

        TextField name = new TextField();
        name.setPromptText("Teacher Name");

        TextField subject = new TextField();
        subject.setPromptText("Subject");

        TextField email = new TextField();
        email.setPromptText("Email");

        TableView<Teacher> table = new TableView<>();

        TableColumn<Teacher, String> nameColumn =
                new TableColumn<>("Name");

        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().name));

        TableColumn<Teacher, String> subjectColumn =
                new TableColumn<>("Subject");

        subjectColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().subject));

        TableColumn<Teacher, String> emailColumn =
                new TableColumn<>("Email");

        emailColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().email));

        table.getColumns().addAll(
                nameColumn, subjectColumn, emailColumn
        );

        table.setItems(teachers);

        Button add = new Button("Add");
        Button update = new Button("Update");
        Button delete = new Button("Delete");

        // ADD
        add.setOnAction(e -> {

            if (!name.getText().isEmpty() &&
                    !subject.getText().isEmpty() &&
                    !email.getText().isEmpty()) {

                teachers.add(new Teacher(
                        name.getText(),
                        subject.getText(),
                        email.getText()
                ));

                name.clear();
                subject.clear();
                email.clear();
            }
        });

        // UPDATE
        update.setOnAction(e -> {

            Teacher selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {

                selected.name = name.getText();
                selected.subject = subject.getText();
                selected.email = email.getText();

                table.refresh();
            }
        });

        // DELETE
        delete.setOnAction(e -> {

            Teacher selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {
                teachers.remove(selected);
            }
        });

        table.setOnMouseClicked(e -> {

            Teacher selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {

                name.setText(selected.name);
                subject.setText(selected.subject);
                email.setText(selected.email);
            }
        });

        HBox buttons = new HBox(10, add, update, delete);

        VBox layout = new VBox(15,
                title, name, subject, email, buttons, table);

        layout.setPadding(new Insets(20));

        return layout;
    }

    // ================= GRADE MANAGEMENT =================

    public VBox gradePage() {

        Label title = new Label("Grade Management");

        TextField studentName = new TextField();
        studentName.setPromptText("Student Name");

        TextField subject = new TextField();
        subject.setPromptText("Subject");

        TextField grade = new TextField();
        grade.setPromptText("Grade");

        TableView<Grade> table = new TableView<>();

        TableColumn<Grade, String> nameColumn =
                new TableColumn<>("Student");

        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().studentName));

        TableColumn<Grade, String> subjectColumn =
                new TableColumn<>("Subject");

        subjectColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().subject));

        TableColumn<Grade, String> gradeColumn =
                new TableColumn<>("Grade");

        gradeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().grade));

        table.getColumns().addAll(
                nameColumn, subjectColumn, gradeColumn
        );

        table.setItems(grades);

        Button add = new Button("Add");
        Button update = new Button("Update");
        Button delete = new Button("Delete");

        // ADD
        add.setOnAction(e -> {

            if (!studentName.getText().isEmpty() &&
                    !subject.getText().isEmpty() &&
                    !grade.getText().isEmpty()) {

                grades.add(new Grade(
                        studentName.getText(),
                        subject.getText(),
                        grade.getText()
                ));

                studentName.clear();
                subject.clear();
                grade.clear();
            }
        });

        // UPDATE
        update.setOnAction(e -> {

            Grade selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {

                selected.studentName = studentName.getText();
                selected.subject = subject.getText();
                selected.grade = grade.getText();

                table.refresh();
            }
        });

        // DELETE
        delete.setOnAction(e -> {

            Grade selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {
                grades.remove(selected);
            }
        });

        table.setOnMouseClicked(e -> {

            Grade selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {

                studentName.setText(selected.studentName);
                subject.setText(selected.subject);
                grade.setText(selected.grade);
            }
        });

        HBox buttons = new HBox(10, add, update, delete);

        VBox layout = new VBox(15,
                title, studentName, subject, grade, buttons, table);

        layout.setPadding(new Insets(20));

        return layout;
    }

    // ================= STUDENT CLASS =================

    class Student {

        String name;
        String age;
        String email;

        Student(String name, String age, String email) {

            this.name = name;
            this.age = age;
            this.email = email;
        }
    }

    // ================= TEACHER CLASS =================

    class Teacher {

        String name;
        String subject;
        String email;

        Teacher(String name, String subject, String email) {

            this.name = name;
            this.subject = subject;
            this.email = email;
        }
    }

    // ================= GRADE CLASS =================

    class Grade {

        String studentName;
        String subject;
        String grade;

        Grade(String studentName, String subject, String grade) {

            this.studentName = studentName;
            this.subject = subject;
            this.grade = grade;
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        launch(args);
    }
}