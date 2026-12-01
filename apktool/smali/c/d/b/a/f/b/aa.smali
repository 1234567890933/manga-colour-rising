.class public final Lc/d/b/a/f/b/aa;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/d/hc;

.field public final synthetic c:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lc/d/b/a/e/d/hc;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/aa;->c:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    iput-object p2, p0, Lc/d/b/a/f/b/aa;->b:Lc/d/b/a/e/d/hc;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/aa;->c:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->b:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->t()Lc/d/b/a/f/b/w9;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/f/b/aa;->b:Lc/d/b/a/e/d/hc;

    iget-object v2, p0, Lc/d/b/a/f/b/aa;->c:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    iget-object v2, v2, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->b:Lc/d/b/a/f/b/w4;

    invoke-virtual {v2}, Lc/d/b/a/f/b/w4;->B()Z

    move-result v2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/w9;->O(Lc/d/b/a/e/d/hc;Z)V

    return-void
.end method
