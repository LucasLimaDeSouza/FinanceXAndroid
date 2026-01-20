package com.example.financexandroid.presentation.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.financexandroid.presentation.data.local.model.InvoiceModel
import com.example.financexandroid.presentation.data.local.model.InvoiceRoomModel
import com.example.financexandroid.presentation.data.local.repository.InvoiceRepository
import com.example.financexandroid.presentation.uistate.UiState
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FinancexViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    val repository = mockk<InvoiceRepository>()
    private lateinit var viewModel: FinancexViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = FinancexViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    val listInvoicesMockk = listOf(
        InvoiceModel(
            id = 1,
            description = "teste",
            value = 100,
            income_or_outcome = 1,
            other_information = "teste",
            date = "teste/teste/teste",
            date_positive_state = "teste/teste/teste",
            date_negative_state = "teste/teste/teste",
        ),
        InvoiceModel(
            id = 2,
            description = "teste",
            value = 100,
            income_or_outcome = 1,
            other_information = "teste",
            date = "teste/teste/teste",
            date_positive_state = "teste/teste/teste",
            date_negative_state = "teste/teste/teste",
        )
    )

    @Test
    fun `when a view model for chamada, retornar uma lista de invoices`() = runTest {


        coEvery { repository.getAllInvoices() } returns flowOf(listInvoicesMockk)
        assertEquals(
            listInvoicesMockk,
            listOf(
                InvoiceModel(
                    id = 1,
                    description = "teste",
                    value = 100,
                    income_or_outcome = 1,
                    other_information = "teste",
                    date = "teste/teste/teste",
                    date_positive_state = "teste/teste/teste",
                    date_negative_state = "teste/teste/teste",
                ),

                InvoiceModel(
                    id = 2,
                    description = "teste",
                    value = 100,
                    income_or_outcome = 1,
                    other_information = "teste",
                    date = "teste/teste/teste",
                    date_positive_state = "teste/teste/teste",
                    date_negative_state = "teste/teste/teste",
                )
            )
        )

        viewModel.getAllInvoices()

        advanceUntilIdle()

        val uiState = viewModel.invoices.value
        assertEquals("Devem ser iguais", listInvoicesMockk ,(uiState as UiState.Success).data )
        assertTrue("Deve ser Success", uiState is UiState.Success)


    }

    @Test
    fun `teste para identificar o que foi passado no updateInvoice`() = runTest {
        // Arrange
        coEvery { repository.updateInvoice(any()) } returns Unit
        coEvery { repository.getAllInvoices() } returns flowOf(emptyList())

        val invoiceModel = InvoiceModel(
            id = 1,
            description = "Teste",
            value = 100,
            income_or_outcome = 1,
            other_information = "Teste",
            date = "01/01/2024",
            date_positive_state = "",
            date_negative_state = ""
        )

        // Act
        viewModel.updateInvoice(invoiceModel)
        advanceUntilIdle()


        // Assert
        coVerify {// se chegou o que a viewmodel mandou
            repository.updateInvoice(
                match { roomModel ->
                    roomModel.id == 1 &&
                            roomModel.description == "Teste" &&
                            roomModel.value == 100 &&
                            roomModel.income_or_outcome == true
                }
            )
        }
    }

    @Test
    fun `teste para identificar o que foi deletado no deleteInvoice`() = runTest {
        // Arrange
        coEvery { repository.getAllInvoices() } returns flowOf(emptyList())
        coEvery { repository.deletInvoice(any()) } returns Unit

        val invoice = InvoiceModel(
            id = 1,
            description = "teste",
            value = 100,
            income_or_outcome = 1,
            other_information = "teste",
            date = "teste/teste/teste",
            date_positive_state = "teste/teste/teste",
            date_negative_state = "teste/teste/teste",
        )

        //Act
        viewModel.deleteInvoice(invoice)
        advanceUntilIdle()

        //Assert

        coVerify {
            repository.deletInvoice(
                match { invoiceRoomModel ->
                    invoiceRoomModel.id == 1 &&
                    invoiceRoomModel.description == "teste" &&
                    invoiceRoomModel.value == 100 &&
                    invoiceRoomModel.income_or_outcome == true
                }
            )
        }
    }

    @Test
    fun `teste para estado vazio`() = runTest {

        coEvery { repository.getAllInvoices() } returns flowOf(emptyList())

        viewModel.getAllInvoices()

        advanceUntilIdle()

        val state = viewModel.invoices.value
        assertTrue(state is UiState.Success)

        val successState = state as UiState.Success
        assertEquals(0, successState.data.size)


    }

    @Test
    fun `teste para estado com valor maior que zero`() = runTest {
        coEvery { repository.getAllInvoices() } returns flowOf(listInvoicesMockk)

        viewModel.getAllInvoices()

        advanceUntilIdle()

        val state = viewModel.invoices.value
        assertTrue(state is UiState.Success)

        val sccessState = state as UiState.Success
        assertEquals(2, sccessState.data.size)

    }

}