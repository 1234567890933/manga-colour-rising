.class public Lb/w/l$a$a;
.super Lb/w/k;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/w/l$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/f/a;

.field public final synthetic b:Lb/w/l$a;


# direct methods
.method public constructor <init>(Lb/w/l$a;Lb/f/a;)V
    .locals 0

    iput-object p1, p0, Lb/w/l$a$a;->b:Lb/w/l$a;

    iput-object p2, p0, Lb/w/l$a$a;->a:Lb/f/a;

    invoke-direct {p0}, Lb/w/k;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lb/w/h;)V
    .locals 2

    iget-object v0, p0, Lb/w/l$a$a;->a:Lb/f/a;

    iget-object v1, p0, Lb/w/l$a$a;->b:Lb/w/l$a;

    iget-object v1, v1, Lb/w/l$a;->c:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Lb/f/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1, p0}, Lb/w/h;->v(Lb/w/h$d;)Lb/w/h;

    return-void
.end method
