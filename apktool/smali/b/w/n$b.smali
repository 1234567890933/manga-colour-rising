.class public Lb/w/n$b;
.super Lb/w/k;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/w/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Lb/w/n;


# direct methods
.method public constructor <init>(Lb/w/n;)V
    .locals 0

    invoke-direct {p0}, Lb/w/k;-><init>()V

    iput-object p1, p0, Lb/w/n$b;->a:Lb/w/n;

    return-void
.end method


# virtual methods
.method public a(Lb/w/h;)V
    .locals 1

    iget-object p1, p0, Lb/w/n$b;->a:Lb/w/n;

    iget-boolean v0, p1, Lb/w/n;->B:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lb/w/h;->F()V

    iget-object p1, p0, Lb/w/n$b;->a:Lb/w/n;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lb/w/n;->B:Z

    :cond_0
    return-void
.end method

.method public e(Lb/w/h;)V
    .locals 2

    iget-object v0, p0, Lb/w/n$b;->a:Lb/w/n;

    iget v1, v0, Lb/w/n;->A:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lb/w/n;->A:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lb/w/n;->B:Z

    invoke-virtual {v0}, Lb/w/h;->m()V

    :cond_0
    invoke-virtual {p1, p0}, Lb/w/h;->v(Lb/w/h$d;)Lb/w/h;

    return-void
.end method
