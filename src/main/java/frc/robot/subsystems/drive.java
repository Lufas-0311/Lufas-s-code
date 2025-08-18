// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class drive extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
    private final TalonFX m_test_motor1 = new TalonFX(1, "rio");
    private final TalonFX m_test_motor2 = new TalonFX(2, "rio");
    private final TalonFX m_test_motor3 = new TalonFX(3, "rio");
    private final TalonFX m_test_motor4 = new TalonFX(4, "rio");
    //请求制，需要一个request
    private final VoltageOut m_test_motor1_request = new VoltageOut(0.0);
    private final VoltageOut m_test_motor2_request = new VoltageOut(0.0);
    private final VoltageOut m_test_motor3_request = new VoltageOut(0.0);
    private final VoltageOut m_test_motor4_request = new VoltageOut(0.0);

    //实际控制
    //控制电机  1.控制电机位置
    //          2.控制电机速度
    //高级的控制方法     本质上也是优化速度控制和位置控制
    

    //withPosition()  能够将高级的控制请求和底层的位置控制建立联系
    //withVelocity()  能够将高级的控制请求和底层的速度控制建立联系
    public Command motor_Voltage_Command(double Voltage){
      return run(()->{
        setmotorVoltage(Voltage);// Set the motor to move at 1000 units per second
      });
    }
    public Command motor_Voltage_Command2(double Voltage){
      return run(()->{
        setmotorVoltage1(Voltage);// Set the motor to move at 1000 units per second
      });
    }

    public void setmotorVoltage(double vol) {
      m_test_motor1.setControl(m_test_motor1_request.withOutput(vol));
      m_test_motor2.setControl(m_test_motor2_request.withOutput(vol));
      
    }
    public void setmotorVoltage1(double vol) {
      m_test_motor3.setControl(m_test_motor3_request.withOutput(vol));
      m_test_motor4.setControl(m_test_motor4_request.withOutput(vol));
    }
   

  public drive() {
      
    
      var motorEncoderConfigs = new CANcoderConfiguration();
      motorEncoderConfigs.MagnetSensor.MagnetOffset=0.0;//offset
      motorEncoderConfigs.MagnetSensor.AbsoluteSensorDiscontinuityPoint=0.5;
      motorEncoderConfigs.MagnetSensor.SensorDirection=SensorDirectionValue.Clockwise_Positive;


      // motorEncoder configs
      var motorConfigs = new TalonFXConfiguration();

      motorConfigs.Slot0.kS = 0.2;
      motorConfigs.Slot0.kV = 0.0;
      motorConfigs.Slot0.kA = 0;
      motorConfigs.Slot0.kP = 3;
      motorConfigs.Slot0.kI = 0;
      motorConfigs.Slot0.kD = 0;
      motorConfigs.MotionMagic.MotionMagicAcceleration = 100; // Acceleration is around 40 rps/s
      motorConfigs.MotionMagic.MotionMagicCruiseVelocity = 200; // Unlimited cruise velocity
      motorConfigs.MotionMagic.MotionMagicExpo_kV = 0.12; // kV is around 0.12 V/rps
      motorConfigs.MotionMagic.MotionMagicExpo_kA = 0.1; // Use a slower kA of 0.1 V/(rps/s)
      motorConfigs.MotionMagic.MotionMagicJerk = 0; // Jerk is around 0

      m_test_motor1.getConfigurator().apply(motorConfigs);
      m_test_motor2.getConfigurator().apply(motorConfigs);
      m_test_motor3.getConfigurator().apply(motorConfigs);
      m_test_motor4.getConfigurator().apply(motorConfigs);
    }

  
}
/*subSystem：子系统
 * 控制机器人
 * 把所有控制程序（主系统）拆分成多个小的部分（子系统）
 * 再把所有的子系统组合起来
 * 这样就可以单独调试机器的某一个功能
 */




/*command:命令
 * 可以把我们编写的代码转换成机器人的动作
 * 自己封装好方法
 * 在command里面调用自己写的方法实现功能
 * 简单的command写法，完全类似于一个方法的封装
 * 
 * 
 * 复杂的command:多个简单的command组合起来
 * 把复杂的东西简单化
 */



 /*
  * frc编程不同于其他编程的一些特点
  * 1.其他情况下编程的循环： for while      受限于电脑的运行情况和配置
  * 但是在frc里，没有显示的for while
  * periodic():每20毫秒循环一次            相对来说更加稳定
  * 可以在periodic里面写 for 或者 while循环
  */