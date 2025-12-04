package com.example.entrenamiento;

import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.entrenamiento.fragments.DetalleEntrenamientoFragment;
import com.example.entrenamiento.fragments.ListaEntrenamientosFragment;
import com.example.entrenamiento.fragments.NuevoEntrenamientoDialogFragment;
import com.example.entrenamiento.model.Entrenamiento;

public class MainActivity extends AppCompatActivity implements
        ListaEntrenamientosFragment.OnEntrenamientoSelectedListener,
        NuevoEntrenamientoDialogFragment.OnEntrenamientoAddedListener {

    private ListaEntrenamientosFragment listaFragment;
    private FrameLayout fragmentContainerDetalle;
    private Entrenamiento ultimoEntrenamientoSeleccionado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Restaurar estado
        if (savedInstanceState != null) {
            ultimoEntrenamientoSeleccionado = (Entrenamiento) savedInstanceState.getSerializable("ultimoEntrenamientoSeleccionado");
        }

        // Configurar colores
        if (getSupportActionBar() != null) {
            getSupportActionBar().setBackgroundDrawable(
                    new ColorDrawable(Color.parseColor("#FF6200EE"))
            );
            getSupportActionBar().setTitle(Html.fromHtml(
                    "<font color='#FFFFFF'>ENTRENAMIENTOS</font>"
            ));
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.parseColor("#FF3700B3"));
        }

        fragmentContainerDetalle = findViewById(R.id.fragmentContainerDetalle);
        setupBackPressedCallback();

        // SOLUCIÓN CLAVE: Configurar fragments basado en orientación ACTUAL
        configurarFragmentsIniciales();
        configurarOrientacion();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("ultimoEntrenamientoSeleccionado", ultimoEntrenamientoSeleccionado);
    }

    private void setupBackPressedCallback() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                boolean isLandscape = getResources().getConfiguration().orientation ==
                        Configuration.ORIENTATION_LANDSCAPE;

                if (!isLandscape && getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                    ultimoEntrenamientoSeleccionado = null;
                } else {
                    setEnabled(false);
                    MainActivity.super.onBackPressed();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // SOLUCIÓN: Cuando rota, reconfigurar COMPLETAMENTE los fragments
        reorganizarFragmentsParaNuevaOrientacion(newConfig.orientation);
        configurarOrientacion();
    }

    // NUEVO MÉTODO: Reorganizar fragments cuando cambia la orientación
    private void reorganizarFragmentsParaNuevaOrientacion(int nuevaOrientacion) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction transaction = fm.beginTransaction();

        // 1. Limpiar ambos contenedores
        Fragment fragmentLista = fm.findFragmentById(R.id.fragmentContainerLista);
        Fragment fragmentDetalle = fm.findFragmentById(R.id.fragmentContainerDetalle);

        if (fragmentLista != null) {
            transaction.remove(fragmentLista);
        }
        if (fragmentDetalle != null) {
            transaction.remove(fragmentDetalle);
        }

        // 2. Poner la LISTA SIEMPRE en el panel izquierdo
        if (listaFragment == null) {
            listaFragment = new ListaEntrenamientosFragment();
            listaFragment.setOnEntrenamientoSelectedListener(this);
        }
        transaction.replace(R.id.fragmentContainerLista, listaFragment);

        // 3. Si estamos en LANDSCAPE y había un entrenamiento seleccionado
        //    ponerlo en el panel DERECHO
        if (nuevaOrientacion == Configuration.ORIENTATION_LANDSCAPE &&
                ultimoEntrenamientoSeleccionado != null) {

            DetalleEntrenamientoFragment detalleFragment =
                    DetalleEntrenamientoFragment.newInstance(ultimoEntrenamientoSeleccionado);
            transaction.replace(R.id.fragmentContainerDetalle, detalleFragment);
        }

        transaction.commit();
    }

    // NUEVO MÉTODO: Configurar fragments iniciales
    private void configurarFragmentsIniciales() {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction transaction = fm.beginTransaction();

        // Siempre poner la lista en el contenedor izquierdo
        if (listaFragment == null) {
            listaFragment = new ListaEntrenamientosFragment();
            listaFragment.setOnEntrenamientoSelectedListener(this);
        }
        transaction.replace(R.id.fragmentContainerLista, listaFragment);

        // Si estamos en landscape y hay un entrenamiento seleccionado previamente
        // mostrarlo en el panel derecho
        boolean isLandscape = getResources().getConfiguration().orientation ==
                Configuration.ORIENTATION_LANDSCAPE;

        if (isLandscape && ultimoEntrenamientoSeleccionado != null) {
            DetalleEntrenamientoFragment detalleFragment =
                    DetalleEntrenamientoFragment.newInstance(ultimoEntrenamientoSeleccionado);
            transaction.replace(R.id.fragmentContainerDetalle, detalleFragment);
        }

        transaction.commit();
    }

    private void configurarOrientacion() {
        boolean isLandscape = getResources().getConfiguration().orientation ==
                Configuration.ORIENTATION_LANDSCAPE;

        if (fragmentContainerDetalle != null) {
            if (isLandscape) {
                // Mostrar panel derecho
                fragmentContainerDetalle.setVisibility(FrameLayout.VISIBLE);

                FrameLayout listaContainer = findViewById(R.id.fragmentContainerLista);
                LinearLayout.LayoutParams listaParams = new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.MATCH_PARENT, 1);
                listaContainer.setLayoutParams(listaParams);

                LinearLayout.LayoutParams detalleParams = new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.MATCH_PARENT, 1);
                fragmentContainerDetalle.setLayoutParams(detalleParams);

            } else {
                // Ocultar panel derecho
                fragmentContainerDetalle.setVisibility(FrameLayout.GONE);

                FrameLayout listaContainer = findViewById(R.id.fragmentContainerLista);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.MATCH_PARENT);
                listaContainer.setLayoutParams(params);
            }
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            mostrarDialogoNuevoEntrenamiento();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onEntrenamientoSelected(Entrenamiento entrenamiento) {
        // Guardar la última selección
        ultimoEntrenamientoSeleccionado = entrenamiento;

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction transaction = fm.beginTransaction();

        boolean isLandscape = getResources().getConfiguration().orientation ==
                Configuration.ORIENTATION_LANDSCAPE;

        if (isLandscape) {
            // LANDSCAPE: Lista izquierda, Detalle derecha
            DetalleEntrenamientoFragment detalleFragment =
                    DetalleEntrenamientoFragment.newInstance(entrenamiento);
            transaction.replace(R.id.fragmentContainerDetalle, detalleFragment);

        } else {
            // PORTRAIT: Reemplazar lista con detalle (navegación)
            DetalleEntrenamientoFragment detalleFragment =
                    DetalleEntrenamientoFragment.newInstance(entrenamiento);
            transaction.replace(R.id.fragmentContainerLista, detalleFragment);
            transaction.addToBackStack("detalle");
        }

        transaction.commit();
    }

    private void mostrarDialogoNuevoEntrenamiento() {
        NuevoEntrenamientoDialogFragment dialog = new NuevoEntrenamientoDialogFragment();
        dialog.setOnEntrenamientoAddedListener(this);
        dialog.show(getSupportFragmentManager(), "NuevoEntrenamientoDialog");
    }

    @Override
    public void onEntrenamientoAdded() {
        // Actualizar lista
        if (listaFragment != null) {
            listaFragment.actualizarLista();
        }

        // Resetear selección
        ultimoEntrenamientoSeleccionado = null;

        // Si estamos en landscape, limpiar panel derecho
        boolean isLandscape = getResources().getConfiguration().orientation ==
                Configuration.ORIENTATION_LANDSCAPE;
        if (isLandscape && fragmentContainerDetalle != null) {
            // Remover cualquier detalle del panel derecho
            FragmentManager fm = getSupportFragmentManager();
            FragmentTransaction transaction = fm.beginTransaction();
            Fragment detalleActual = fm.findFragmentById(R.id.fragmentContainerDetalle);
            if (detalleActual != null) {
                transaction.remove(detalleActual);
            }
            transaction.commit();
        }
    }
}