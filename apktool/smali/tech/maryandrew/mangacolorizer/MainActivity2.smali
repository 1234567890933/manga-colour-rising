.class public Ltech/maryandrew/mangacolorizer/MainActivity2;
.super Lb/b/c/g;
.source ""


# instance fields
.field public o:Landroid/widget/RelativeLayout;

.field public p:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d001f

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    const p1, 0x7f0a0196

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RelativeLayout;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity2;->p:Landroid/widget/RelativeLayout;

    const p1, 0x7f0a0201

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RelativeLayout;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity2;->o:Landroid/widget/RelativeLayout;

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity2;->p:Landroid/widget/RelativeLayout;

    new-instance v0, Ltech/maryandrew/mangacolorizer/MainActivity2$a;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/MainActivity2$a;-><init>(Ltech/maryandrew/mangacolorizer/MainActivity2;)V

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity2;->o:Landroid/widget/RelativeLayout;

    new-instance v0, Ltech/maryandrew/mangacolorizer/MainActivity2$b;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/MainActivity2$b;-><init>(Ltech/maryandrew/mangacolorizer/MainActivity2;)V

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
