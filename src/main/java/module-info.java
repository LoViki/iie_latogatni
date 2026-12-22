/*
* File: module-info.java // csak a "requires transitive javafx.graphics;" hozzáadva
* Author: Lovas Viktor
* Copyright: 2026, Lovas Viktor
* Group: Szoft II-E
* Date: 2026-12-22
* Github: https://github.com/LoViki/iie_latogatni.git
* Licenc: MIT
*/

module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.example to javafx.fxml;
    exports com.example;
}
