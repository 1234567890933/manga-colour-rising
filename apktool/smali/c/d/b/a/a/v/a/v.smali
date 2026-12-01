.class public final Lc/d/b/a/a/v/a/v;
.super Lc/d/b/a/a/v/a/o;
.source ""


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/a/v/a/o;-><init>(Landroid/app/Activity;)V

    return-void
.end method


# virtual methods
.method public final a3(Landroid/os/Bundle;)V
    .locals 0

    const-string p1, "AdOverlayParcel is null or does not contain valid overlay type."

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    const/4 p1, 0x4

    iput p1, p0, Lc/d/b/a/a/v/a/o;->x:I

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method
