.class public final Lc/d/b/a/f/b/c6;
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

    iput-object p1, p0, Lc/d/b/a/f/b/c6;->c:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    iput-object p2, p0, Lc/d/b/a/f/b/c6;->b:Lc/d/b/a/e/d/hc;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/c6;->c:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->b:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->x()Lc/d/b/a/f/b/s7;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/f/b/c6;->b:Lc/d/b/a/e/d/hc;

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->b()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/c5;->t()V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lc/d/b/a/f/b/s7;->I(Z)Lc/d/b/a/f/b/ba;

    move-result-object v2

    new-instance v3, Lc/d/b/a/f/b/w7;

    invoke-direct {v3, v0, v2, v1}, Lc/d/b/a/f/b/w7;-><init>(Lc/d/b/a/f/b/s7;Lc/d/b/a/f/b/ba;Lc/d/b/a/e/d/hc;)V

    invoke-virtual {v0, v3}, Lc/d/b/a/f/b/s7;->z(Ljava/lang/Runnable;)V

    return-void
.end method
