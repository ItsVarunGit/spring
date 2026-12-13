package com.core;
//new
import java.io.PrintStream;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        if (System.out.getClass() == PrintStream.class) {
            System.out.writeln(String.valueOf("Hello World!"));
        } else {
            synchronized (System.out) {
                System.out.print("Hello World!");
                System.out.newLine();
            }
        }
    }
}



// spring is a framework of java







// we should know what is a framework to understand spring framework






// what is a framework?:-framework is a programming essentially a pre build structure that help a developer to build a software more efficiently
// we are devs and so many devs who make application
// but think when we develop application,that time developer do so much work in development ,even tools comes, developers do so much work in development
// ,lets check why developer has to do so much works and also dont have to do so much work,
// ,in initial days,there is pranit as a developer to build a web application by java,and he hadnot idea of framework,so he will use core java and core technologies.in java,there is servlet to make web application(especially for writing server side program).and jsp in java used to make pages.
// problem arise when we have to write manually to build features.when dev do manual works by self,work is done but problem is errors and less efficient for building features.
// to build good feature ,there should be 1 no of development and 1 no of testing,means if development done in 1 year then there should be 1 year of good testing,still there are high chances of errors.
// like praneet wants to build web application,he has to write login program from scratch,and  to write a controller ,he has to write full logic from scratch,and it will be so hardworking.
// Solution of this found when actual team real devs engineers help devs like us and saw a pattern there are multiple problems which are very important and common,every developer doing these same problems,like login page ,and everyone faced these common problem  and finding solution for it,
// so praneet make a project,where there will be code of every solution of every basic problem,basic features and common things.that mean they made predefined structure,means help to use the predefined structure as project instead of building from scratch for making project,like security feature.
// this predefined structure thing is called framework.


















// what is spring framework?
// spring framework is a java framework.it make work of java easy.
// which work get easily of java

// spring framework can be defined in 2 ways
// it is a 1. dependency injection(main topic) and 2. inversion of control(main topic) framework
// dependency injection and inversion of control both are heart of spring framework







//when we make application,there are so many dependencies,
//for example there is a yash thakur likes maggie,everyday he ate maggie,and so he will depend on eating maggie before going to work.
//same thing is happing in software development industry,when we build application.
//for example,creating virtual car with program and depended on some other objects and itself as an object,it depends on objects such has wheels,and this is called dependency.
//        every time,some object depends on some other objects. and humans are also objects because we depends on parents.
//parents are dependencies on which human depends. we should know who is dependcies and who depends on dependencies.
//a object can depend on many things and can depend on one things and many object can depend on one or many object or a object can depend on one object.
//a car depends on many n dependencies such us car engine,diesel,wheels,carborater,steering,etc.
//a car cant run without these dependencies just like softwares cant run without dependencies.
//
//
//
//
//
//
//
//
//
//
//
//
//
//suppose you are creating a banking application
//it depends on several dependencies things ,1. s1 ,2.s2, 3.s3 and 4.s4
//if you want to run banking application,you needs these dependencies on which application depends.
//
//what is the relationship of dependencies within program?
//ans. when we build software and this things is present in classes
//we can make classes to depends on other classes in java oops paragidm
//object of car depends  on wheel object,engine object,etc
//and now the main answer of this question and how spring help in this scenario:-
//these objects are made by devs and now who will manage dependencies:currently by kartik,but there are thousand to lakh dependencies,and these dependencies will depend on each other,so manually managing these dependencies is very difficult for kartik ,so there must be a program  to manage these dependencies automatically.
//
//we were managing dependencies manually by own,now we will give this management control to a automatic program or robot called spring container or ioc container and this entire process is called Inversion of control.


















































what is dependency injection?
when one s/w depends on other s/w,named o1 and o2 respectively, like o1 is depended on o2 to work,when program is run,we manually inject dependencies in classes,this is called injecting.
and injection process given to ioc container for automatic injection to avoid manually injection.ioc container work is loose coupling(even on runtime) not tight coupling(manual work of injecting)


































