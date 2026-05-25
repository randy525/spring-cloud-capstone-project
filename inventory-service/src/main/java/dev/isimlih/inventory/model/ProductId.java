package dev.isimlih.inventory.model;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ProductId {

    @CsvBindByName(column = "uniq_id")
    private String uniqId;

}
