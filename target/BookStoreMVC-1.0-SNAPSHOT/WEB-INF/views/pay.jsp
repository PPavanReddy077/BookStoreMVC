<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>PayMent</title>
<script src="https://checkout.razorpay.com/v1/checkout.js"></script>
</head>
<body>
	<h3>Processing Payment...</h3>
	<h3>Order ID: <%= request.getAttribute("orderId") %></h3>
	<h3>Amount: <%= (int)(request.getAttribute("amountPaise"))/ 100.0 %> </h3>
	
	<script>
		var options = {
	    	key: "<%= request.getAttribute("key") %>",
		    amount: "<%= request.getAttribute("amountPaise") %>",
	    	currency: "INR",
	    	order_id: "<%= request.getAttribute("orderId") %>",
	    	name: "BookStore",
		    description: "Book Purchase",
	
    		handler: function (response) {
	        	window.location.href =
        	    	"<%=request.getContextPath()%>/success" +
	    	        "?paymentId=" + response.razorpay_payment_id +
		            "&orderId=" + response.razorpay_order_id +
        	    	"&bookid=" + "<%= request.getAttribute("bookid") %>"+
        	    	"&amountPaise=" + "<%= request.getAttribute("amountPaise") %>";
    			}
			};

		new Razorpay(options).open();
	</script>
	

</body>
</html>