.class public Lb/b/c/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a/d/b;


# instance fields
.field public final synthetic a:Lb/b/c/g;


# direct methods
.method public constructor <init>(Lb/b/c/g;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/f;->a:Lb/b/c/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 2

    iget-object p1, p0, Lb/b/c/f;->a:Lb/b/c/g;

    invoke-virtual {p1}, Lb/b/c/g;->t()Lb/b/c/i;

    move-result-object p1

    invoke-virtual {p1}, Lb/b/c/i;->j()V

    iget-object v0, p0, Lb/b/c/f;->a:Lb/b/c/g;

    .line 1
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->e:Lb/t/b;

    .line 2
    iget-object v0, v0, Lb/t/b;->b:Lb/t/a;

    const-string v1, "androidx:appcompat"

    .line 3
    invoke-virtual {v0, v1}, Lb/t/a;->a(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {p1, v0}, Lb/b/c/i;->m(Landroid/os/Bundle;)V

    return-void
.end method
