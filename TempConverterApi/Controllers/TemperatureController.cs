using Microsoft.AspNetCore.Mvc;

namespace TempConverterApi.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class TemperatureController : ControllerBase
    {
        // GET: api/temperature/ConvertCelsiusToFahrenheit/25
        [HttpGet("ConvertCelsiusToFahrenheit/{celsius}")]
        public ActionResult<double> ConvertCelsiusToFahrenheit(double celsius)
        {
            // Formula: F = (Celsius * 9 / 5) + 32
            double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
            return Ok(fahrenheit);
        }
    }
}