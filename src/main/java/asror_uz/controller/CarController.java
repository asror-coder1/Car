//package asror_uz.controller;
//
//import asror_uz.dto.CarDto;
//import asror_uz.model.Car;
//import asror_uz.model.Result;
//import asror_uz.service.CarService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/car")
//@CrossOrigin(origins = "http://127.0.0.1:5500", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
//public class CarController {
//
//    @Autowired
//    CarService carService;
//
//    // Create
//    @PostMapping
//    public Result add(@RequestBody CarDto carDto){
//        Result result = carService.create(carDto);
//        return result;
//    }
//
//    // Read id bilan
//    @GetMapping("/{id}")
//    public Car byid(@PathVariable Long id){
//        Car serviceByid = carService.getByid(id);
//        return serviceByid;
//    }
//
//    // Read all
//    @GetMapping
//    public List<Car> all(){
//        return carService.getall();
//    }
//
//    // Update
//    @PutMapping("/{id}")
//    public Result edit(@PathVariable Long id , @RequestBody CarDto carDto ){
//        return carService.update(id, carDto);
//    }
//
//    // Delete
//    @DeleteMapping("/{id}")
//    public Result delete(@PathVariable Long id){
//        Result delete = carService.delete(id);
//        return delete;
//    }
//}


package asror_uz.controller;

import asror_uz.dto.CarDto;
import asror_uz.model.Car;
import asror_uz.model.Result;
import asror_uz.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/car")
public class CarController {

    @Autowired
    CarService carService;

    @PostMapping
    public Result add(@RequestBody CarDto carDto){
        return carService.create(carDto);
    }

    @GetMapping("/{id}")
    public Car byid(@PathVariable Long id){
        return carService.getByid(id);
    }

    @GetMapping
    public List<Car> all(){
        return carService.getall();
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody CarDto carDto){
        return carService.update(id, carDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id){
        return carService.delete(id);
    }
}