
function step1()
{
    var myPromise=new Promise((resolve,reject)=>{
        setTimeout(()=>{
            console.log("Step1")
            resolve
        },0)
    });
    return myPromise;   
}

function step2()
{
    var myPromise=new Promise((resolve,reject)=>{
        setTimeout(()=>{
            console.log("Step2")
            resolve()
        },0)
    });
    return myPromise;   
}
step1()
.then(step2)
.then()
.then()
.catch(erro=>console.log(erro))

console.log("Welcome1");
console.log("Welcome2");
console.log("Welcome3");