package com.example.ecomorderservice.services;

import com.example.ecomorderservice.client.InventoryClient;
import com.example.ecomorderservice.dto.Inventory;
import com.example.ecomorderservice.exceptions.CustomRunTimeException;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
//import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

//    private final RestTemplate restTemplate;v `
//
//    public OrderService(RestTemplate restTemplate){
//        this.restTemplate=restTemplate;
//    }

    private final RestClient restClient;


    private final InventoryClient inventoryClient;

    public OrderService(RestClient restClient, InventoryClient inventoryClient) {
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
    }

    public String placeOrder(Long productId) {
        //TODO Call inventory service to check stock

        // Rest Template Example
//        String response = restTemplate.getForObject("http://localhost:8082/inventory/"+productId,String.class);
//        return "IN STOCK".equals(response)? "ORDER PLACED" : "PRODUCT OUT OF STOCK";


        //
        // Simple Rest Client Example
       /*
        ResponseEntity<Inventory> entity = restClient.get()
                .uri("http://localhost:8082/inventory/{productId}", productId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,((request, response) -> {
                    throw new CustomRunTimeException(response.getStatusCode(),response.getHeaders());
                }))
                .toEntity(Inventory.class);

        */

//        System.out.println(entity.getStatusCode());
//        return "IN STOCK".equals(entity.getBody())? "ORDER PLACED" : "PRODUCT OUT OF STOCK";
        //-return "ORDER PLACED";

//        updateInventory(entity.getBody());
//        return entity.getBody() != null && entity.getBody().getQuantity() > 0 ? "Order Placed Successfully" : "Product Out of Stock";

//        Object exchange = restClient.get()
//                .uri("http://localhost:8082/inventory/{productId}", productId)
//                .exchange(((clientRequest, clientResponse) -> {
//                    if(clientResponse.getStatusCode().is4xxClientError()){
//                        throw new CustomRunTimeException(clientResponse.getStatusCode(),clientResponse.getHeaders());
//                    }
//                    else{
//                        return clientResponse.getBody();
//                    }
//                }));

        Inventory inventory = inventoryClient.getInventory(productId);

        int quantity = inventory.getQuantity();

        updateInventory(inventory);

        return quantity>0? "ORDER PLACED SUCCESSFULLY" : "PRODUCT OUT OF STOCK";

    }



    private void updateInventory(Inventory inventory){
        inventory.setQuantity(inventory.getQuantity()-1);
        restClient.post()
                .uri("http://localhost:8082/inventory")
                .body(inventory)
                .retrieve()
                .toBodilessEntity();
    }

}
