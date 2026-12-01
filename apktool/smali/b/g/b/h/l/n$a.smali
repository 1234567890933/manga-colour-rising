.class public Lb/g/b/h/l/n$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/g/b/h/l/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Lb/g/b/h/l/n;Lb/g/b/h/d;Lb/g/b/d;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iget-object p1, p2, Lb/g/b/h/d;->D:Lb/g/b/h/c;

    invoke-virtual {p3, p1}, Lb/g/b/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lb/g/b/h/d;->E:Lb/g/b/h/c;

    invoke-virtual {p3, p1}, Lb/g/b/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lb/g/b/h/d;->F:Lb/g/b/h/c;

    invoke-virtual {p3, p1}, Lb/g/b/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lb/g/b/h/d;->G:Lb/g/b/h/c;

    invoke-virtual {p3, p1}, Lb/g/b/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lb/g/b/h/d;->H:Lb/g/b/h/c;

    invoke-virtual {p3, p1}, Lb/g/b/d;->o(Ljava/lang/Object;)I

    return-void
.end method
