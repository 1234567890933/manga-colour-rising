.class public final Lc/d/b/a/e/a/n41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/n81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/n81<",
        "Landroid/os/Bundle;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/os2;

.field public final b:Lc/d/b/a/e/a/tm;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/os2;Lc/d/b/a/e/a/tm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/n41;->a:Lc/d/b/a/e/a/os2;

    iput-object p2, p0, Lc/d/b/a/e/a/n41;->b:Lc/d/b/a/e/a/tm;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Landroid/os/Bundle;

    sget-object v0, Lc/d/b/a/e/a/w2;->X2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/n41;->b:Lc/d/b/a/e/a/tm;

    iget v1, v1, Lc/d/b/a/e/a/tm;->d:I

    if-lt v1, v0, :cond_0

    const-string v0, "app_open_version"

    const-string v1, "2"

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/n41;->a:Lc/d/b/a/e/a/os2;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget v0, v0, Lc/d/b/a/e/a/os2;->b:I

    const/4 v1, 0x1

    const-string v2, "avo"

    if-ne v0, v1, :cond_2

    const-string v0, "p"

    :goto_0
    invoke-virtual {p1, v2, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_2
    const/4 v1, 0x2

    if-ne v0, v1, :cond_3

    const-string v0, "l"

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method
