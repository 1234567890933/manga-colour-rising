.class public final Lc/d/b/a/a/v/a/n;
.super Lc/d/b/a/a/v/b/z;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/a/v/a/o;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/a/v/a/o;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/a/v/a/n;->b:Lc/d/b/a/a/v/a/o;

    invoke-direct {p0}, Lc/d/b/a/a/v/b/z;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->u:Lc/d/b/a/a/v/b/j0;

    .line 2
    iget-object v2, p0, Lc/d/b/a/a/v/a/n;->b:Lc/d/b/a/a/v/a/o;

    iget-object v2, v2, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v2, v2, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    iget v2, v2, Lc/d/b/a/a/v/l;->g:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 3
    iget-object v1, v1, Lc/d/b/a/a/v/b/j0;->a:Ljava/util/Map;

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Bitmap;

    if-eqz v1, :cond_0

    .line 4
    iget-object v0, v0, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 5
    iget-object v2, p0, Lc/d/b/a/a/v/a/n;->b:Lc/d/b/a/a/v/a/o;

    iget-object v3, v2, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    iget-object v2, v2, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v2, v2, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    iget-boolean v4, v2, Lc/d/b/a/a/v/l;->e:Z

    iget v2, v2, Lc/d/b/a/a/v/l;->f:F

    invoke-virtual {v0, v3, v1, v4, v2}, Lc/d/b/a/a/v/b/d;->d(Landroid/content/Context;Landroid/graphics/Bitmap;ZF)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    sget-object v1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v2, Lc/d/b/a/a/v/a/m;

    invoke-direct {v2, p0, v0}, Lc/d/b/a/a/v/a/m;-><init>(Lc/d/b/a/a/v/a/n;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method
