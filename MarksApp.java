import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.*;

public class MarksApp extends Application {
private static final Path FILE = Paths.get("marks.csv");
private final ObservableList<Student> masterData =
FXCollections.observableArrayList();
private FilteredList<Student> filtered;
private final Label summaryLabel = new Label();
private final ComboBox<String> filterBox = new ComboBox<>();
private final TextField searchField = new TextField();

@Override
public void start(Stage stage) {
loadFromFile();

TextField rollField = new TextField();
rollField.setPromptText("Roll No");
TextField nameField = new TextField();
nameField.setPromptText("Name");
ComboBox<String> subjectBox = new ComboBox<>(
FXCollections.observableArrayList(
"Maths", "COA", "Java", "DSA", "SE", "English"));
subjectBox.setPromptText("Subject");
TextField marksField = new TextField();
marksField.setPromptText("Marks (0-100)");
Button addBtn = new Button("Add Record");

HBox form = new HBox(10, rollField, nameField,
subjectBox, marksField, addBtn);
form.setPadding(new Insets(10));

filterBox.setItems(FXCollections.observableArrayList(
"All", "Maths", "COA", "Java", "DSA", "SE", "English"));
filterBox.setValue("All");
searchField.setPromptText("Search by name");
HBox filterBar = new HBox(10, new Label("Subject:"),
filterBox, searchField);
filterBar.setPadding(new Insets(0, 10, 10, 10));

filtered = new FilteredList<>(masterData, s -> true);
TableView<Student> table = new TableView<>(filtered);
table.getColumns().add(this.<String>col("Roll No", "rollNo"));
table.getColumns().add(this.<String>col("Name", "name"));
table.getColumns().add(this.<String>col("Subject", "subject"));
table.getColumns().add(this.<Double>col("Marks", "marks"));
table.getColumns().add(this.<String>col("Grade", "grade"));
table.setColumnResizePolicy(
TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

Button deleteBtn = new Button("Delete Selected");
HBox bottom = new HBox(15, deleteBtn, summaryLabel);
bottom.setPadding(new Insets(10));

addBtn.setOnAction(e -> {
try {
String roll = rollField.getText().trim();
String name = nameField.getText().trim();
String subject = subjectBox.getValue();
double marks = Double.parseDouble(marksField.getText().trim());
if (roll.isEmpty() || name.isEmpty() || subject == null)
throw new IllegalArgumentException("Fill all fields.");
if (marks < 0 || marks > 100)
throw new IllegalArgumentException(
"Marks must be between 0 and 100.");
Student s = new Student(roll, name, subject, marks);
masterData.add(s);
appendToFile(s);
updateSummary();
rollField.clear(); nameField.clear();
marksField.clear(); subjectBox.setValue(null);
} catch (NumberFormatException ex) {
showAlert("Marks must be a valid number.");
} catch (IllegalArgumentException ex) {
showAlert(ex.getMessage());
}
});

deleteBtn.setOnAction(e -> {
Student sel = table.getSelectionModel().getSelectedItem();
if (sel == null) {
showAlert("Select a record to delete.");
return;
}
masterData.remove(sel);
saveAllToFile();
updateSummary();
});

filterBox.setOnAction(e -> applyFilter());
searchField.textProperty().addListener((o, a, b) -> applyFilter());

updateSummary();
VBox root = new VBox(form, filterBar, table, bottom);
VBox.setVgrow(table, Priority.ALWAYS);
stage.setTitle("Student Marks Record Manager");
stage.setScene(new Scene(root, 800, 500));
stage.show();
}

private <T> TableColumn<Student, T> col(String title, String prop) {
TableColumn<Student, T> c = new TableColumn<>(title);
c.setCellValueFactory(new PropertyValueFactory<>(prop));
return c;
}

private void applyFilter() {
String subj = filterBox.getValue();
String text = searchField.getText().toLowerCase().trim();
filtered.setPredicate(s ->
(subj == null || subj.equals("All")
|| s.getSubject().equals(subj))
&& s.getName().toLowerCase().contains(text));
}

// ----- File handling -----
private void loadFromFile() {
if (!Files.exists(FILE)) return;
try (BufferedReader br = Files.newBufferedReader(FILE)) {
String line;
while ((line = br.readLine()) != null) {
if (line.isBlank()) continue;
try { masterData.add(Student.fromCSV(line)); }
catch (Exception ignored) { }
}
} catch (IOException e) {
showAlert("Could not read file: " + e.getMessage());
}
}

private void appendToFile(Student s) {
try (BufferedWriter bw = Files.newBufferedWriter(FILE,
StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
bw.write(s.toCSV());
bw.newLine();
} catch (IOException e) {
showAlert("Could not save: " + e.getMessage());
}
}

private void saveAllToFile() {
try (BufferedWriter bw = Files.newBufferedWriter(FILE)) {
for (Student s : masterData) {
bw.write(s.toCSV());
bw.newLine();
}
} catch (IOException e) {
showAlert("Could not save: " + e.getMessage());
}
}

// ----- Summary and fail alert -----
private void updateSummary() {
if (masterData.isEmpty()) {
summaryLabel.setText("No records yet.");
summaryLabel.setStyle("");
return;
}
double total = 0, max = 0;
int fails = 0;
for (Student s : masterData) {
total += s.getMarks();
max = Math.max(max, s.getMarks());
if (s.getGrade().equals("Fail")) fails++;
}
summaryLabel.setText(String.format(
"Average: %.2f | Highest: %.0f | Fails: %d",
total / masterData.size(), max, fails));
summaryLabel.setStyle(fails > 0
? "-fx-text-fill: red; -fx-font-weight: bold;"
: "-fx-text-fill: green; -fx-font-weight: bold;");
}

private void showAlert(String msg) {
new Alert(Alert.AlertType.ERROR, msg).showAndWait();
}

public static void main(String[] args) {
launch(args);
}
}
