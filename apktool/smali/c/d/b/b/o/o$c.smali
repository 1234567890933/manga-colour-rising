.class public Lc/d/b/b/o/o$c;
.super Lc/d/b/b/o/w;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/b/b/o/o;->G0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/b/o/w<",
        "TS;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/b/o/o;


# direct methods
.method public constructor <init>(Lc/d/b/b/o/o;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/o/o$c;->a:Lc/d/b/b/o/o;

    invoke-direct {p0}, Lc/d/b/b/o/w;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    iget-object p1, p0, Lc/d/b/b/o/o$c;->a:Lc/d/b/b/o/o;

    .line 1
    sget v0, Lc/d/b/b/o/o;->B0:I

    invoke-virtual {p1}, Lc/d/b/b/o/o;->H0()V

    .line 2
    iget-object p1, p0, Lc/d/b/b/o/o$c;->a:Lc/d/b/b/o/o;

    .line 3
    iget-object v0, p1, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    .line 4
    iget-object p1, p1, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    .line 5
    invoke-interface {p1}, Lc/d/b/b/o/d;->m()Z

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setEnabled(Z)V

    return-void
.end method
