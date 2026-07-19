
let userData = {};
document.getElementById("sendOtpBtn").addEventListener("click",function()
{

    const mobileNumber = document.getElementById("mobileNumber").value;
    if(mobileNumber.length !== 10) {
        document.getElementById("message").innerHTML = "Please enter a valid 10-digit mobile number.";
        return;
    }
    fetch("/otp/send?mobileNumber=" + mobileNumber,{
        method:"POST"
    })
        .then(response => response.text())
        .then(data =>{
            document.getElementById("message").innerHTML = data;

        })
        .catch(error => {
            document.getElementById("message").innerHTML = "Failed to send OTP";
            console.error(error);
        })
});

document.getElementById("verifyBtn").addEventListener("click",function(){

    userData = {
        name:document.getElementById("name").value,
        gender:document.getElementById("gender").value,
        address:document.getElementById("address").value,
        mobileNumber:document.getElementById("mobileNumber").value,
        otp:document.getElementById("otp").value
    };

    fetch("/otp/verify",{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(userData)
    })
        .then(response => response.text())
        .then(data => {
            document.getElementById("message").innerHTML = data;
        })
        .catch(error => {
            document.getElementById("message").innerHTML = "OTP Verification Failed";
            console.error(error);
        })
});