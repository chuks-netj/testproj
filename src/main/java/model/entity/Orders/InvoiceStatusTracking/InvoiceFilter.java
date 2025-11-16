package model.entity.Orders.InvoiceStatusTracking;

import Procurement.model.enums.OrdersEnums.InvoiceStatusTracking.PaymentStatus;

import java.time.LocalDate;

public class InvoiceFilter
{
    private String ALL;
    private String invoiceNumber;
    private String poNumber;
    private LocalDate issueDate;
    private Long value;
    private PaymentStatus paymentStatus;
    private String paymentDate;

}
