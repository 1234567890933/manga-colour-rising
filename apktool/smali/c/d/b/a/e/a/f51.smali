.class public final synthetic Lc/d/b/a/e/a/f51;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/n81;


# instance fields
.field public final a:Lc/d/b/a/e/a/g51;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/g51;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/f51;->a:Lc/d/b/a/e/a/g51;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/f51;->a:Lc/d/b/a/e/a/g51;

    check-cast p1, Landroid/os/Bundle;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/g51;->a:Lc/d/b/a/e/a/yc1;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/yc1;->a:Ljava/lang/String;

    const-string v1, "key_schema"

    .line 3
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
