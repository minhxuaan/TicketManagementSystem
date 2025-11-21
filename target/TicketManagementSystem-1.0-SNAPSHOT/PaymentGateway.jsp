<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
  String paymentIds = request.getParameter("paymentIds");
  if (paymentIds==null || paymentIds.trim().isEmpty()){
    out.println("No payments"); return;
  }
  String[] pidArr = paymentIds.split(",");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Payment Gateway</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    </head>
    <body class="bg-light">
<jsp:include page="Header.jsp"/>
<div class="container mt-5 pt-5">
  <h3>Scan QR to Pay</h3>
  <p>Open your e-wallet (MOMO/ZaloPay) → Scan QR below, complete payment on phone.</p>


    <div class="text-center">
    <%
      // Gộp tất cả paymentIds thành 1 chuỗi QR
      String allPids = String.join(",", pidArr);
      String qrData = "PAYMENT://" + allPids;  // ví dụ: PAYMENT://3,4,5
      String qrUrl = "https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=" 
                     + java.net.URLEncoder.encode(qrData, "UTF-8");
    %>
    <h5>Payments: <%= allPids %></h5>
    <img src="<%= qrUrl %>" alt="qr-all" class="mb-3" />
    <div>
      <a class="btn btn-sm btn-outline-primary" 
         href="MobileConfirm?paymentIds=<%= allPids %>" 
         target="_blank">Simulate Scan + Confirm (all)</a>
    </div>
  </div>


  <div id="status" class="mt-4">Waiting for payment...</div>
</div>

<script>
const paymentIds = "<%= paymentIds %>".split(",");
function checkStatus(){
  fetch('CheckPayments?paymentIds=' + encodeURIComponent(paymentIds.join(',')))
    .then(r => r.json())
    .then(data => {
      // data { paid: true/false, paidIds: [..] }
      if(data.paid){
        // tất cả đã thanh toán => chuyển invoice
        window.location.href = 'Invoice.jsp?paymentIds=' + encodeURIComponent(paymentIds.join(','));
      } else {
        let paidIds = data.paidIds || [];
        document.getElementById('status').innerText = 'Paid: ' + paidIds.join(',') + ' | Waiting: ' + paymentIds.filter(id=>!paidIds.includes(id)).join(',');
      }
    }).catch(e => console.error(e));
}
// poll 3s
setInterval(checkStatus, 3000);
</script>
</body>
</html>
