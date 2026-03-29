package pages;

import base.BasePage;
import objectrepository.DataTablesOR;

public class DataTablesPage extends BasePage {

    public void clickDataTablesLink() {
        waitAndClick(DataTablesOR.sortableDataTables);
    }

    public void dataTableHeader() {
        waitAndGetText(DataTablesOR.headerDataTable);
    }

    public void table1() {

    }
}

