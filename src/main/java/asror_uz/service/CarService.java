package asror_uz.service;

import asror_uz.dto.CarDto;
import asror_uz.model.Car;
import asror_uz.model.Result;
import asror_uz.repository.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.smartcardio.Card;
import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    CarRepo carRepo;

//    CRUD

    public Result create(CarDto carDto){
        Car car = new Car();
        car.setName(carDto.getName());
        car.setModel(carDto.getModel());
        car.setPrice(carDto.getPrice());
        car.setColor(carDto.getColor());

        carRepo.save(car);
        return new Result("Saqlandi" , true);
    }

//    Read -> 2 ta turga bolinadu

//    1 - hamma userlarni olish yani -> all
//    2 - userlarni <id>si orqali olish

//    Read idsi bo'yicha olish
    public Car getByid(Long id){
        Optional<Car> carOptional = carRepo.findById(id);
        return carOptional.get();
    }
//    Read all ya'ni hammasini olish

    public List<Car> getall(){
        List<Car> carList = carRepo.findAll();
        return carList;
    }
//    Update
    public Result update(Long id , CarDto carDto){
        Optional<Car> optional = carRepo.findById(id);
        if (optional.isPresent()){
            Car car = optional.get();
            car.setName(carDto.getName());
            car.setModel(carDto.getModel());
            car.setPrice(carDto.getPrice());
            car.setColor(carDto.getColor());
            carRepo.save(car);

            return  new Result("O'zagratirildi" , true);
        }
        return new Result("Id topilmadi" ,false);
    }
//    Delete
    public Result delete(Long id){
        carRepo.deleteById(id);
        return new Result("deleted" , true);
    }

}
