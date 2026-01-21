package com.brevitaz.FreshMeal.authentication.services;

import com.brevitaz.FreshMeal.authentication.dtos.*;
import com.brevitaz.FreshMeal.entities.FoodPartner;
import com.brevitaz.FreshMeal.repositories.DeliveryPartnerRepo;
import com.brevitaz.FreshMeal.repositories.FoodPartnerRepo;
import com.brevitaz.FreshMeal.repositories.ParentRepo;
import com.brevitaz.FreshMeal.repositories.SchoolRepo;
import com.brevitaz.FreshMeal.entities.DeliveryPartner;
import com.brevitaz.FreshMeal.entities.Parent;
import com.brevitaz.FreshMeal.entities.School;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final ParentRepo parentRepo;
    private final SchoolRepo schoolRepo ;
    private final DeliveryPartnerRepo deliveryPartnerRepo;
    private final FoodPartnerRepo foodPartnerRepo ;

    public AuthService (ParentRepo parentRepo,
                        SchoolRepo schoolRepo,
                        DeliveryPartnerRepo deliveryPartnerRepo,
                        FoodPartnerRepo foodPartnerRepo)
    {
        this.parentRepo = parentRepo ;
        this.schoolRepo = schoolRepo;
        this.deliveryPartnerRepo = deliveryPartnerRepo;
        this.foodPartnerRepo = foodPartnerRepo;
    }

    public GeneralRegisterResponse makeGeneralResponse(String name)
    {
        return new GeneralRegisterResponse(name) ;
    }

    public GeneralRegisterResponse createNewParent(ParentRegisterRequest parentRegisterRequest){

        Parent parent = new Parent();
        parent.setName(parentRegisterRequest.getName());
        parent.setPhone(parentRegisterRequest.getPhone());
        parent.setCity(parentRegisterRequest.getCity());
        parent.setRelationType(parentRegisterRequest.getRelationType());
        parent.setPincode(parentRegisterRequest.getPincode());
        parent.setAddress(parentRegisterRequest.getAddress());
        parent.setPassword(parentRegisterRequest.getPassword());

        if(parentRegisterRequest.getEmail() != null) {
            parent.setEmail(parentRegisterRequest.getEmail());
        }

        parentRepo.save(parent);


        return makeGeneralResponse(parent.getName()) ;

    }

    public GeneralRegisterResponse createNewSchool(SchoolRegistrationRequest schoolRegistrationRequest) {
        School sc = new School() ;

        sc.setName(schoolRegistrationRequest.getName());
        sc.setAddress(schoolRegistrationRequest.getAddress());
        sc.setCity(schoolRegistrationRequest.getCity());
        sc.setPincode(schoolRegistrationRequest.getPincode());

        schoolRepo.save(sc);


        return makeGeneralResponse(sc.getName());
    }

    public GeneralRegisterResponse createNewDeliveryPartner(DeliveryPartnerRegisterRequest deliveryPartnerRegisterRequest) {
        DeliveryPartner dp = new DeliveryPartner();
        dp.setName(deliveryPartnerRegisterRequest.getName());
        dp.setPhon(deliveryPartnerRegisterRequest.getPhone());
        dp.setVehicleType(deliveryPartnerRegisterRequest.getVehicleType());
        dp.setEmail(deliveryPartnerRegisterRequest.getEmail());
        dp.setPassword(deliveryPartnerRegisterRequest.getPassword());

        deliveryPartnerRepo.save(dp);
        return makeGeneralResponse(dp.getName());
    }

    public GeneralRegisterResponse createNewFoodPartner(FoodPartnerRegisterRequest foodPartnerRegisterRequest) {
        FoodPartner pr = new FoodPartner();
        pr.setName(foodPartnerRegisterRequest.getName());
        pr.setPhon(foodPartnerRegisterRequest.getPhone());
        pr.setPassword(foodPartnerRegisterRequest.getPassword());
        pr.setAddress(foodPartnerRegisterRequest.getAddress());
        pr.setCity(foodPartnerRegisterRequest.getCity());
        pr.setPincode(foodPartnerRegisterRequest.getPincode());

        foodPartnerRepo.save(pr);

        return makeGeneralResponse(pr.getName());
    }
}
