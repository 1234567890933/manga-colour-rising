.class public Lb/w/c$a;
.super Lb/w/k;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/w/c;->K(Landroid/view/View;FF)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;


# direct methods
.method public constructor <init>(Lb/w/c;Landroid/view/View;)V
    .locals 0

    iput-object p2, p0, Lb/w/c$a;->a:Landroid/view/View;

    invoke-direct {p0}, Lb/w/k;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lb/w/h;)V
    .locals 3

    iget-object v0, p0, Lb/w/c$a;->a:Landroid/view/View;

    .line 1
    sget-object v1, Lb/w/s;->a:Lb/w/y;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {v1, v0, v2}, Lb/w/y;->e(Landroid/view/View;F)V

    .line 2
    iget-object v0, p0, Lb/w/c$a;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v1, v0}, Lb/w/y;->a(Landroid/view/View;)V

    .line 4
    invoke-virtual {p1, p0}, Lb/w/h;->v(Lb/w/h$d;)Lb/w/h;

    return-void
.end method
