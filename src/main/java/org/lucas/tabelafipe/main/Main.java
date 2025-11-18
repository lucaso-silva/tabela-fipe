package org.lucas.tabelafipe.main;

import org.lucas.tabelafipe.models.DataCode;
import org.lucas.tabelafipe.models.Vehicle;
import org.lucas.tabelafipe.services.ConsumeAPI;
import org.lucas.tabelafipe.services.DataConverter;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private Scanner in = new Scanner(System.in);
    private final String url = "https://fipe.parallelum.com.br/api/v2/"; //{vehicleType}/brands/{brandId}/models/{modelId}/years/{yearId}"
    private ConsumeAPI consumeAPI = new ConsumeAPI();
    private DataConverter dataConverter = new DataConverter();

    public void menu() {
        String data = "";
        boolean flag = true;
        String vehicleType = "";
        String choice = "";

        do{
            System.out.println("""
                    ****** Choose a vehicle type ******
                    1. Cars
                    2. Motorcycles
                    3. Trucks
                    ***********************************
                    """);

            choice = in.nextLine();

            if (choice.equals("1") || choice.toLowerCase().contains("car")) {
                vehicleType = "cars/brands/";
                data = consumeAPI.getData(url + vehicleType);
                flag = false;
            }else if (choice.equals("2") || choice.toLowerCase().contains("motor")) {
                vehicleType = "motorcycles/brands/";
                data = consumeAPI.getData(url + vehicleType);
//            System.out.println(data);
                flag = false;
            }else if (choice.equals("3") || choice.toLowerCase().contains("truck")) {
                vehicleType = "trucks/brands/";
                data = consumeAPI.getData(url + vehicleType);
//            System.out.println(data);
                flag = false;
            }else {
                System.out.println("Invalid choice");
            }
        }while(flag);


        List<DataCode> brandCodes = dataConverter.getDataList(data, DataCode.class);
        brandCodes.stream()
                .sorted(Comparator.comparing(DataCode::name))
                .forEach(System.out::println);

        System.out.println("""
                *******************************************************
                   Choose one of the Brand's Code above to continue:
                *******************************************************
                """);

        String brandId = in.nextLine();

        data = consumeAPI.getData(url + vehicleType + brandId +"/models/");
        List<DataCode> modelsCode = dataConverter.getDataList(data, DataCode.class);
        modelsCode.stream()
                .sorted(Comparator.comparing(DataCode::name))
                .forEach(System.out::println);

        System.out.println("""
                *******************************************************
                   Enter a model to continue
                *******************************************************
                """);

        String modelVehicle = in.nextLine();
        List<DataCode> modelsFiltered = modelsCode.stream()
                .filter(m -> m.name().toLowerCase().contains(modelVehicle.toLowerCase()))
                .collect(Collectors.toList());

        modelsFiltered.forEach(System.out::println);

        System.out.println("""
                *******************************************************
                   Choose one of the Model's Code above to continue:
                *******************************************************
                """);

        String modelId = in.nextLine();

        data = consumeAPI.getData(url + vehicleType + brandId +"/models/"+ modelId +"/years/");

        List<DataCode> years = dataConverter.getDataList(data, DataCode.class);
        List<Vehicle> vehicles = new ArrayList<>();

        for (DataCode year : years) {
            data = consumeAPI.getData(url + vehicleType + brandId + "/models/" + modelId + "/years/" + year.code());
            Vehicle vehicle = dataConverter.getData(data, Vehicle.class);
            vehicles.add(vehicle);
        }

        System.out.println("""
                *****************************************************
                             Vehicles' price per year
                *****************************************************
                """);
        vehicles.forEach(System.out::println);
    }
}
