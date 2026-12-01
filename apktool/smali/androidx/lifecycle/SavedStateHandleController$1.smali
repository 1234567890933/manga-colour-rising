.class public Landroidx/lifecycle/SavedStateHandleController$1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/p/e;


# instance fields
.field public final synthetic a:Lb/p/d;

.field public final synthetic b:Lb/t/a;


# virtual methods
.method public d(Lb/p/g;Lb/p/d$a;)V
    .locals 0

    sget-object p1, Lb/p/d$a;->ON_START:Lb/p/d$a;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Landroidx/lifecycle/SavedStateHandleController$1;->a:Lb/p/d;

    check-cast p1, Lb/p/h;

    const-string p2, "removeObserver"

    .line 1
    invoke-virtual {p1, p2}, Lb/p/h;->c(Ljava/lang/String;)V

    iget-object p1, p1, Lb/p/h;->a:Lb/c/a/b/a;

    invoke-virtual {p1, p0}, Lb/c/a/b/a;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object p1, p0, Landroidx/lifecycle/SavedStateHandleController$1;->b:Lb/t/a;

    const-class p2, Landroidx/lifecycle/SavedStateHandleController$a;

    invoke-virtual {p1, p2}, Lb/t/a;->c(Ljava/lang/Class;)V

    :cond_0
    return-void
.end method
